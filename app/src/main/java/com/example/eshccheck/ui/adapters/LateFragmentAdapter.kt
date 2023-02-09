package com.example.eshccheck.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.eshccheck.R
import com.example.eshccheck.databinding.LateUserRvItemRawBinding
import com.example.eshccheck.ui.model.DataUi

class LateFragmentAdapter(private val listener: Listener)
    : ListAdapter<DataUi, LateFragmentAdapter.MainHolder>(ItemCallback), View.OnClickListener {

    override fun onClick(v: View) {
        val user = v.tag as DataUi
        when (v.id) {
            R.id.txt_phone_late -> listener.dial(user)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainHolder {
        val view = LateUserRvItemRawBinding
            .inflate(LayoutInflater.from(parent.context), parent, false)

        view.txtPhoneLate.setOnClickListener(this)

        return MainHolder(view)
    }

    override fun onBindViewHolder(holder: MainHolder, position: Int) {
        val user = getItem(position)

        holder.binding.apply {
            root.tag = user
            txtPhoneLate.tag = user

            txtIdLate.animation = AnimationUtils
                .loadAnimation(holder.binding.root.context, R.anim.fade_transition_animation)
            txtTimeLate.text = user.time
            txtNameLate.text = user.fullName
            txtAddressLate.text = user.locationAddress
            txtIdLate.text = user.id
            txtPhoneLate.text = user.phoneUser
        }
    }

    class MainHolder(val binding: LateUserRvItemRawBinding) : RecyclerView.ViewHolder(binding.root)

    interface Listener {
        fun dial(user: DataUi)
    }

    object ItemCallback : DiffUtil.ItemCallback<DataUi>() {
        override fun areItemsTheSame(oldItem: DataUi, newItem: DataUi) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: DataUi, newItem: DataUi) = oldItem == newItem
    }
}