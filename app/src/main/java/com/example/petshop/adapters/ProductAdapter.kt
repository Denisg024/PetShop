package com.example.petshop.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.ProductDetailActivity
import com.example.petshop.R
import com.example.petshop.models.Product
import com.example.petshop.utils.CartManager

class ProductAdapter(

    private val listaProductos: MutableList<Product>,
    private val onEdit: (Product) -> Unit,
    private val onDelete: (Product) -> Unit,
    private val isSeller: Boolean

) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val imagen: ImageView =
            itemView.findViewById(R.id.imgProducto)

        val nombre: TextView =
            itemView.findViewById(R.id.txtNombre)

        val precio: TextView =
            itemView.findViewById(R.id.txtPrecio)

        val botonComprar: Button =
            itemView.findViewById(R.id.btnComprar)

        val btnEdit: Button =
            itemView.findViewById(R.id.btnEdit)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ProductViewHolder(vista)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {

        val producto = listaProductos[position]

        holder.nombre.text = producto.nombre
        holder.precio.text = producto.precio
        holder.imagen.setImageResource(producto.imagen)

        // Mostrar botones solo para vendedor
        if (isSeller) {

            holder.btnEdit.visibility = View.VISIBLE
            holder.btnDelete.visibility = View.VISIBLE

        } else {

            holder.btnEdit.visibility = View.GONE
            holder.btnDelete.visibility = View.GONE
        }

        // Abrir detalle producto
        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                ProductDetailActivity::class.java
            )

            intent.putExtra("nombre", producto.nombre)
            intent.putExtra("precio", producto.precio)
            intent.putExtra("imagen", producto.imagen)

            holder.itemView.context.startActivity(intent)
        }

        // Agregar al carrito
        holder.botonComprar.setOnClickListener {

            CartManager.addProduct(producto)

            Toast.makeText(
                holder.itemView.context,
                "${producto.nombre} agregado al carrito",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Editar producto
        holder.btnEdit.setOnClickListener {

            onEdit(producto)
        }

        // Eliminar producto
        holder.btnDelete.setOnClickListener {

            onDelete(producto)

            Toast.makeText(
                holder.itemView.context,
                "Producto eliminado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int {

        return listaProductos.size
    }
}