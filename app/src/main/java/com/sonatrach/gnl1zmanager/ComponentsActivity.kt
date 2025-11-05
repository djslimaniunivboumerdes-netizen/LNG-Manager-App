package com.sonatrach.gnl1zmanager

     import android.os.Bundle
     import android.widget.TextView
     import android.widget.Toast
     import androidx.appcompat.app.AppCompatActivity
     import androidx.recyclerview.widget.LinearLayoutManager
     import androidx.recyclerview.widget.RecyclerView
     import com.sonatrach.gnl1zmanager.adapters.ComponentAdapter
     import com.sonatrach.gnl1zmanager.models.Component
     import java.io.BufferedReader
     import java.io.InputStreamReader
     import java.util.regex.Pattern

     class ComponentsActivity : AppCompatActivity() {

         private lateinit var recycler: RecyclerView
         private val components = mutableListOf<Component>()

         override fun onCreate(savedInstanceState: Bundle?) {
             super.onCreate(savedInstanceState)
             setContentView(R.layout.activity_components)

             val code = intent.getStringExtra("code") ?: ""
             findViewById<TextView>(R.id.componentHeaderTitle).text = "Composants de: $code"

             setupRecyclerView()
             loadComponentsFromAssets(code)
         }

         private fun setupRecyclerView() {
             recycler = findViewById(R.id.componentsRecyclerView)
             recycler.layoutManager = LinearLayoutManager(this)
             recycler.adapter = ComponentAdapter(components)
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

         private fun loadComponentsFromAssets(equipmentCode: String) {
             val fileName = "equipements.csv"
             components.clear()

             try {
                 assets.open(fileName).bufferedReader().use { br ->
                     val header = br.readLine()
                     br.forEachLine { line ->
                         if (line.trim().isEmpty()) return@forEachLine
                         try {
                             val cols = line.split(",")
                             if (cols.size >= 4) {
                                 val code = normalizeCode(cols[0].trim())

                                 if (code.equals(equipmentCode, ignoreCase = true)) {
                                     val codeSH = cols[1].trim()
                                     val desc = cols[2].trim()
                                     val qty = cols[3].trim()

                                     if (codeSH.isNotEmpty() && desc.isNotEmpty()) {
                                         components.add(Component(code, codeSH, desc, qty))
                                     }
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

             recycler.adapter?.notifyDataSetChanged()
         }
     }