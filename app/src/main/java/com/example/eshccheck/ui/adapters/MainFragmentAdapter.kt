package com.example.eshccheck.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.eshccheck.R
import com.example.eshccheck.databinding.MainRvItemRawBinding
import com.example.eshccheck.ui.model.DataUi
import com.example.eshccheck.utils.LoadImage
import com.example.eshccheck.utils.firebase.REF_STORAGE

class MainFragmentAdapter(private val listener: Listener, private val loadImage: LoadImage) :
    ListAdapter<DataUi, MainFragmentAdapter.MainHolder>(ItemCallback), View.OnClickListener {

    override fun onClick(v: View) {
        val user = v.tag as DataUi
        when (v.id) {
            R.id.person_img -> listener.chooseUserPhoto(user)
            R.id.container_main -> listener.chooseUser(user)
            R.id.txt_phone_main -> listener.dial(user)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainHolder {
        val view = MainRvItemRawBinding
            .inflate(LayoutInflater.from(parent.context), parent, false)

        view.personImg.setOnClickListener(this)
        view.containerMain.setOnClickListener(this)
        view.txtPhoneMain.setOnClickListener(this)

        return MainHolder(view)
    }

    override fun onBindViewHolder(holder: MainHolder, position: Int) {
        val user = getItem(position)

        holder.binding.apply {
            root.tag = user
            personImg.tag = user
            containerMain.tag = user
            txtPhoneMain.tag = user

            personImg.animation = AnimationUtils
                .loadAnimation(holder.binding.root.context, R.anim.fade_transition_animation)
            txtNameMain.text = user.fullName
            txtIdMain.text = user.id
            txtPhoneMain.text = user.phoneUser
            loadImage.load(holder.itemView.context, personImg, user.photo )
        }
    }

    class MainHolder(val binding: MainRvItemRawBinding) : RecyclerView.ViewHolder(binding.root)

    interface Listener {
        fun chooseUserPhoto(user: DataUi)
        fun chooseUser(user: DataUi)
        fun dial(user: DataUi)
    }

    object ItemCallback : DiffUtil.ItemCallback<DataUi>() {
        override fun areItemsTheSame(oldItem: DataUi, newItem: DataUi) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: DataUi, newItem: DataUi) = oldItem == newItem
    }
}