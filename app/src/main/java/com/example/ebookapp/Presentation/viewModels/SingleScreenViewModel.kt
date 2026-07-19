package com.example.ebookapp.Presentation.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ebookapp.Presentation.NavBarScreens.homeScreen.PdfBookDataClass

class SingleScreenViewModel : ViewModel() {
    private val _pdfBookDetails = MutableLiveData<PdfBookDataClass>()
    val pdfBookDetails: LiveData<PdfBookDataClass> = _pdfBookDetails


    //set data
    fun setPdfBookDetails(
        title: String,
        filepath: String,
        thumbnailResId: Int,
        author: String,
        price: Int?,
        discountPercent: Int?,
        readLabel: Int?
    ) {
        _pdfBookDetails.value = getPdfBookData(
            (title),
            filepath,
            thumbnailResId,
            author,
            price,
            discountPercent,
            readLabel
        )
    }

    private fun getPdfBookData(
        title: String,
        filepath: String,
        thumbnailResId: Int,
        author: String,
        price: Int?,
        discountPercent: Int?,
        readLabel: Int?
    ): PdfBookDataClass {
        return PdfBookDataClass(
            title = title,
            filepath = filepath,
            thumbnailResId = thumbnailResId,
            author = author,
            price = price,
            discountPercent = discountPercent,
            readLabel = readLabel
        )
    }

}