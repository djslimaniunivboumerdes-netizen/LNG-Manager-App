package com.sonatrach.gnl1zmanager.adapters

     import android.view.LayoutInflater
     import android.view.View
     import android.view.ViewGroup
     import android.widget.TextView
     import androidx.recyclerview.widget.RecyclerView
     import com.sonatrach.gnl1zmanager.R
     import com.sonatrach.gnl1zmanager.models.Component

     class ComponentAdapter(
         private val componentList: List<Component>
     ) : RecyclerView.Adapter<ComponentAdapter.ComponentViewHolder>() {

         override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComponentViewHolder {
             val view = LayoutInflater.from(parent.context)
                 .inflate(R.layout.item_component, parent, false)
             return ComponentViewHolder(view)
         }

         override fun onBindViewHolder(holder: ComponentViewHolder, position: Int) {
             val component = componentList[position]
             holder.codeSHTv.text = component.codeSH
             holder.descriptionTv.text = component.description
             holder.quantityTv.text = "Qty: ${component.quantity}"
         }

         override fun getItemCount(): Int = componentList.size

         class ComponentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
             val codeSHTv: TextView = view.findViewById(R.id.componentCodeSH)
             val descriptionTv: TextView = view.findViewById(R.id.componentDescription)
             val quantityTv: TextView = view.findViewById(R.id.componentQuantity)
         }
     }