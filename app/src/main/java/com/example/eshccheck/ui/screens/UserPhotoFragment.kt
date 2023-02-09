package com.example.eshccheck.ui.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.eshccheck.R
import com.example.eshccheck.databinding.FragmentUserPhotoBinding
import com.example.eshccheck.ui.model.DataUi
import com.example.eshccheck.utils.LoadImage
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class UserPhotoFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentUserPhotoBinding? = null
    private val binding get() = checkNotNull(_binding)
    private val loadImage = LoadImage.Base()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.userPhotoDialogTheme)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserPhotoBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val user = arguments?.get(MainFragment.USER_PHOTO) as DataUi
        loadImage.load(requireContext(), binding.personImgLarge, user.photo)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}