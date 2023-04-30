package com.example.eshccheck.ui.screens

import android.animation.Animator
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.eshccheck.R
import com.example.eshccheck.databinding.FragmentSplashBinding
import com.example.eshccheck.ui.BaseFragment
import com.example.eshccheck.utils.firebase.APP_PREFERENCES
import com.example.eshccheck.utils.firebase.PREF_BOOLEAN_VALUE

class SplashFragment : BaseFragment<FragmentSplashBinding>() {

    private lateinit var preferences: SharedPreferences


    override fun initBinding(inflater: LayoutInflater, container: ViewGroup?) =
        FragmentSplashBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        preferences = requireContext().getSharedPreferences(APP_PREFERENCES, Context.MODE_PRIVATE)

        binding.ltAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationRepeat(animation: Animator?) {
            }

            override fun onAnimationEnd(animation: Animator?) {
//                preferences.edit().putBoolean(PREF_BOOLEAN_VALUE, false).apply()
                findNavController().navigate(R.id.action_splashFragment_to_mainFragment)
            }

            override fun onAnimationCancel(animation: Animator?) {
            }

            override fun onAnimationStart(animation: Animator?) {
            }
        })
    }
}