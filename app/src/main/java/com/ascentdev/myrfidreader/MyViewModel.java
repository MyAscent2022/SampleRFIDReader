package com.ascentdev.myrfidreader;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class MyViewModel extends ViewModel {
    private final MutableLiveData<List<String>> list = new MutableLiveData<>(new ArrayList<>());

    public void setList(String st){
        List<String> l=list.getValue();
        l.add(st);
        list.setValue(l);
    }

    public LiveData<List<String>> getList(){
        return list;
    }

    public void setClearList(){
        list.setValue(new ArrayList<>());
    }


}
