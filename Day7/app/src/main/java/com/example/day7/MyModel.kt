package com.example.day7

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class MyModel(application: Application) : AndroidViewModel(application) {
    var state = MutableLiveData<Boolean>(false)
    fun changeState() {
        if (state.value == true) state.value = false
        else state.value = true
    }
}