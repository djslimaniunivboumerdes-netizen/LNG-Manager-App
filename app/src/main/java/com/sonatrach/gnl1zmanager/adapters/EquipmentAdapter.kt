package com.sonatrach.gnl1zmanager.adapters

     import android.view.LayoutInflater
     import android.view.View
     import android.view.ViewGroup
     import android.widget.Button
     import android.widget.Filter
     import android.widget.Filterable
     import android.widget.TextView
     import androidx.recyclerview.widget.RecyclerView
     import com.sonatrach.gnl1zmanager.R
     import com.sonatrach.gnl1zmanager.models.Equipment
     import java.util.Locale

     class EquipmentAdapter(
         private var equipmentList: List<Equipment>,
         private val listener: OnItemButtonClick
     ) : RecyclerView.Adapter<EquipmentAdapter.EquipmentViewHolder>(), Filterable {

         private var equipmentListFull: List<Equipment> = ArrayList(equipmentList)

         interface OnItemButtonClick {
             fun onInfoClick(equipment: Equipment)
             fun onComponentsClick(equipment: Equipment)
             fun onPidClick(equipment: Equipment)
         }

         override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipmentViewHolder {
             val view = LayoutInflater.from(parent.context)
                 .inflate(R.layout.item_equipment, parent, false)
             return EquipmentViewHolder(view)
         }

         override fun onBindViewHolder(holder: EquipmentViewHolder, position: Int) {
             val eq = equipmentList[position]
             holder.codeTv.text = eq.code
             holder.designationTv.text = eq.designation
             holder.infoBtn.setOnClickListener { listener.onInfoClick(eq) }
             holder.compBtn.setOnClickListener { listener.onComponentsClick(eq) }
             holder.pidBtn.setOnClickListener { listener.onPidClick(eq) }
         }

         override fun getItemCount(): Int = equipmentList.size

         class EquipmentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
             val codeTv: TextView = view.findViewById(R.id.equipmentCode)
             val designationTv: TextView = view.findViewById(R.id.equipmentDesignation)
             val infoBtn: Button = view.findViewById(R.id.btnInfo)
             val compBtn: Button = view.findViewById(R.id.btnComponents)
             val pidBtn: Button = view.findViewById(R.id.btnPid)
         }

         override fun getFilter(): Filter {
             return equipmentFilter
         }

         private val equipmentFilter = object : Filter() {
             override fun performFiltering(constraint: CharSequence?): FilterResults {
                 val filteredList = mutableListOf<Equipment>()

                 if (constraint == null || constraint.isEmpty()) {
                     filteredList.addAll(equipmentListFull)
                 } else {
                     val filterPattern = constraint.toString().lowercase(Locale.getDefault()).trim()
                     for (item in equipmentListFull) {
                         if (item.code.lowercase(Locale.getDefault()).contains(filterPattern) ||
                             item.designation.lowercase(Locale.getDefault()).contains(filterPattern)
                         ) {
                             filteredList.add(item)
                         }
                     }
                 }

                 val results = FilterResults()
                 results.values = filteredList
                 return results
             }

             override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                 equipmentList = results?.values as? List<Equipment> ?: emptyList()
                 notifyDataSetChanged()
             }
         }

         fun updateList(newList: List<Equipment>) {
             equipmentList = newList
             equipmentListFull = ArrayList(newList)
             notifyDataSetChanged()
         }
     }