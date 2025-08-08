package com.ascentdev.myrfidreader;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;


import java.util.List;

public class ListAdapter extends ArrayAdapter<String> {
    private Context mContext;
    int mResource;

    public ListAdapter(Context context, int resource,List<String> st) {
        super(context, resource, st);
        this.mContext = context;
        this.mResource = resource;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        try{

            String st=getItem(position);

            LayoutInflater inflater=LayoutInflater.from(mContext);
            convertView=inflater.inflate(mResource,parent,false);

            TextView txt=(TextView) convertView.findViewById(R.id.txt);

            txt.setText(st);





        }catch (Exception e){
            e.printStackTrace();
        }
        return convertView;
    }
}
