package com.sonatrach.gnl1zmanager

     import android.Manifest
     import android.content.Intent
     import android.content.pm.PackageManager
     import android.net.Uri
     import android.os.Bundle
     import android.os.Environment
     import android.widget.Button
     import android.widget.Toast
     import androidx.appcompat.app.AppCompatActivity
     import androidx.appcompat.widget.SearchView
     import androidx.core.app.ActivityCompat
     import androidx.core.content.ContextCompat
     import androidx.core.content.FileProvider
     import androidx.recyclerview.widget.LinearLayoutManager
     import androidx.recyclerview.widget.RecyclerView
     import com.sonatrach.gnl1zmanager.adapters.EquipmentAdapter
     import com.sonatrach.gnl1zmanager.models.Equipment
     import java.io.BufferedReader
     import java.io.File
     import java.io.InputStreamReader
     import java.util.regex.Pattern

     class MainActivity : AppCompatActivity(), EquipmentAdapter.OnItemButtonClick {

         private lateinit var recycler: RecyclerView
         private lateinit var adapter: EquipmentAdapter
         private val equipments = mutableListOf<Equipment>()

         companion object {
             private const val STORAGE_PERMISSION_CODE = 101
         }

         override fun onCreate(savedInstanceState: Bundle?) {
             super.onCreate(savedInstanceState)
             setContentView(R.layout.activity_main)

             setupRecyclerView()
             setupSearch()

             findViewById<Button>(R.id.refreshButton).setOnClickListener {
                 loadCsvsFromAssets()
             }

             loadCsvsFromAssets()
         }

         private fun setupRecyclerView() {
             recycler = findViewById(R.id.equipmentRecyclerView)
             recycler.layoutManager = LinearLayoutManager(this)
             adapter = EquipmentAdapter(equipments, this)
             recycler.adapter = adapter
         }

         private fun setupSearch() {
             val searchView = findViewById<SearchView>(R.id.searchView)
             searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                 override fun onQueryTextSubmit(query: String?): Boolean {
                     return false
                 }

                 override fun onQueryTextChange(newText: String?): Boolean {
                     adapter.filter.filter(newText)
                     return false
                 }
             })
         }

         private fun normalizeCode(code: String): String {
             val trimmedCode = code.trim().uppercase()
             val pattern = Pattern.compile("([EFG]-\S+)")
             val matcher = pattern.matcher(trimmedCode)
             return if (matcher.find()) {
                 matcher.group(1)
             } else {
                 trimmedCode
             }
         }

         private fun loadCsvsFromAssets() {
             val fileName = "pressions.csv"
             val seen = mutableSetOf<String>()
             equipments.clear()

             try {
                 assets.open(fileName).bufferedReader().use { br ->
                     val header = br.readLine()
                     br.forEachLine { line ->
                         if (line.trim().isEmpty()) return@forEachLine
                         try {
                             val cols = line.split(",")
                             if (cols.size >= 4) {
                                 val code = normalizeCode(cols[0].trim())
                                 val designation = cols[1].trim()
                                 val press = cols[2].trim()
                                 val serie = cols[3].trim()

                                 if (code.isNotEmpty() && !seen.contains(code)) {
                                     seen.add(code)
                                     equipments.add(Equipment(code, designation, press, serie))
                                 }
                             }
                         } catch (e: Exception) {
                             e.printStackTrace()
                         }
                     }
                 }
             } catch (e: Exception) {
                 Toast.makeText(this, "ERREUR: '$fileName' introuvable dans assets", Toast.LENGTH_LONG).show()
                 e.printStackTrace()
             }

             adapter.updateList(equipments)
         }

         override fun onInfoClick(equipment: Equipment) {
             val i = Intent(this, EquipmentInfoActivity::class.java)
             i.putExtra("code", equipment.code)
             i.putExtra("designation", equipment.designation)
             i.putExtra("pressure", equipment.pressure)
             i.putExtra("serial", equipment.serial)
             startActivity(i)
         }

         override fun onComponentsClick(equipment: Equipment) {
             val i = Intent(this, ComponentsActivity::class.java)
             i.putExtra("code", equipment.code)
             startActivity(i)
         }

         override fun onPidClick(equipment: Equipment) {
             if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                 == PackageManager.PERMISSION_DENIED) {

                 ActivityCompat.requestPermissions(
                     this,
                     arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                     STORAGE_PERMISSION_CODE
                 )
             } else {
                 openPidFile(equipment.code)
             }
         }

         private fun openPidFile(code: String) {
             try {
                 val pidFile = File(
                     Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), 
                     "pids/${code}.pdf"
                 )

                 if (!pidFile.exists()) {
                     Toast.makeText(this, "Fichier ${pidFile.name} introuvable", Toast.LENGTH_SHORT).show()
                     return
                 }

                 val uri = FileProvider.getUriForFile(
                     this,
                     "${packageName}.provider",
                     pidFile
                 )

                 val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                     setDataAndType(uri, "application/pdf")
                     addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                 }
                 startActivity(intent)
             } catch (e: Exception) {
                 Toast.makeText(this, "Erreur à l'ouverture du PDF: ${e.message}", Toast.LENGTH_LONG).show()
                 e.printStackTrace()
             }
         }

         override fun onRequestPermissionsResult(
             requestCode: Int, permissions: Array<out String>, grantResults: IntArray
         ) {
             super.onRequestPermissionsResult(requestCode, permissions, grantResults)
             if (requestCode == STORAGE_PERMISSION_CODE) {
                 if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                     Toast.makeText(this, "Permission accordée. Cliquez P&ID à nouveau.", Toast.LENGTH_SHORT).show()
                 } else {
                     Toast.makeText(this, "Permission refusée.", Toast.LENGTH_LONG).show()
                 }
             }
         }
     }