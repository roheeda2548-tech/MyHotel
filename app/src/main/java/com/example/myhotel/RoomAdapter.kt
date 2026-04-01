package com.example.myhotel

import android.content.Context
import android.content.Intent
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class RoomAdapter(
    val context: Context,
    val roomList: List<Room>
) : RecyclerView.Adapter<RoomAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvRoomName)
        val img: ImageView = itemView.findViewById(R.id.imgRoom)
        val btn: Button = itemView.findViewById(R.id.btnBook)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_room, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = roomList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val room = roomList[position]

        holder.name.text = room.name
        holder.img.setImageResource(room.image)

        holder.btn.setOnClickListener {
            val intent = Intent(context, BookingActivity::class.java)
            intent.putExtra("roomName", room.name)
            intent.putExtra("image", room.image)
            intent.putExtra("price", room.price)

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }
}
}
}