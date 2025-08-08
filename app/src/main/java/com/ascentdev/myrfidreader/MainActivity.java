package com.ascentdev.myrfidreader;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ascentdev.myrfidreader.databinding.ActivityMainBinding;
import com.hanmiit.lib.ATRfidManager;
import com.hanmiit.lib.ATRfidReader;
import com.hanmiit.lib.barcode.type.BarcodeType;
import com.hanmiit.lib.device.type.ConnectionState;
import com.hanmiit.lib.rfid.event.ATRfidEventListener;
import com.hanmiit.lib.rfid.exception.ATRfidReaderException;
import com.hanmiit.lib.rfid.type.ActionState;
import com.hanmiit.lib.rfid.type.CommandType;
import com.hanmiit.lib.rfid.type.RemoteKeyState;
import com.hanmiit.lib.rfid.type.ResultCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
//import com.rfid.reader.api.Reader;

public class MainActivity extends AppCompatActivity implements ATRfidEventListener {
    // private Reader reader;

    private ATRfidReader reader;
    private ATRfidEventListener event;
    private ActivityMainBinding binding;
    private MyViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        //reader = ATRfidManager.getInstance();


        viewModel=new MyViewModel();
        observer();
        askBluetoothPermission();
        //connect to bt
//        if (!ATRfidManager.connectMostRecentDevice()) {
//            ATRfidManager.openDeviceListActivity(this);
//        }

        //connect to new bt
        //ATRfidManager.openDeviceListActivity(this);
        //mReader.disconnectDevice();



        binding.inventory.setOnClickListener(v->{
            startInventory();
        });

        binding.stop.setOnClickListener(v->{
            stopInventory();
        });

        binding.clear.setOnClickListener(v->{
            viewModel.setClearList();
            reader.removeAllStoredTags();
        });

    }


    private void startInventory()  {




        if (reader.inventory() != ResultCode.NoError) {

            System.out.println("ERROR. startInventory() - Failed to start inventory()");
            return;
        }

        Toast.makeText(this,"STARTED",Toast.LENGTH_SHORT).show();


        try {
            reader.setPowerGain(300);
        } catch (ATRfidReaderException e) {
            throw new RuntimeException(e);
        }

        System.out.println("INFO. startInventory()");
    }
    //Terminate Inventory function
    private void stopInventory() {
        if (reader.stop() != ResultCode.NoError) {
            System.out.println("ERROR. startInventory() - Failed to stop inventory()");
            return;
        }

        Toast.makeText(this,"STOPPED",Toast.LENGTH_SHORT).show();
        System.out.println("INFO. stopInventory()");
    }

    // Initialize RFID Reader
    private void initATRfidReader() {
        ATRfidManager.setContext(this);
//Determine device can support Bluetooth.
        if (!ATRfidManager.isBluetoothSupported()) {
            AlertDialog.Builder dialog = new
                    AlertDialog.Builder(this);
            dialog.setTitle("");
            dialog.setIcon(android.R.drawable.ic_dialog_alert);
            dialog.setMessage("dgf");
            dialog.setPositiveButton("OK", new
                    DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog,
                                            int which) {

                            finish();
                        }
                    });
            dialog.setCancelable(true);
            dialog.setOnCancelListener(new
                                               DialogInterface.OnCancelListener() {
                                                   @Override
                                                   public void onCancel(DialogInterface dialog) {

                                                   }
                                               });
            dialog.show();
            return;
        }
//If support Bluetooth, check status of Bluetooth.
        ATRfidManager.checkEnableBluetooth(this);


        reader = ATRfidManager.getInstance();
        // reader.setAddress(mDeviceAddress);
        reader.setEventListener(this);
        ATRfidManager.openDeviceListActivity(this);

        //  ATLog.i(TAG, "INFO. initATRfidReader()");
    }

    @Override
    public void onStateChanged(ATRfidReader atRfidReader, ConnectionState connectionState) {

    }

    @Override
    public void onActionChanged(ATRfidReader atRfidReader, ActionState actionState) {

    }

    @Override
    public void onReadedTag(ATRfidReader atRfidReader, ActionState actionState, String s, float v, float v1) {


        viewModel.setList(s);
        //Toast.makeText(MainActivity.this,"RESULT>>>>"+s,Toast.LENGTH_LONG).show();
//        try {
//            Toast.makeText(MainActivity.this,"RESULT>>>>"+reader.getPowerGain()+"     "+reader.getPowerGainRange(),Toast.LENGTH_LONG).show();
//        } catch (ATRfidReaderException e) {
//            throw new RuntimeException(e);
//        }
//        mTotalTagCount++;
//        adpTags.addTag(tag, rssi, phase);
//        txtCount.setText(String.format(Locale.US, "%d",
//                adpTags.getCount()));
//        txtTotalCount.setText("" + mTotalTagCount);
    }

    @Override
    public void onAccessResult(ATRfidReader atRfidReader, ResultCode resultCode, ActionState actionState, String s, String s1, float v, float v1) {

    }

    @Override
    public void onCommandComplete(ATRfidReader atRfidReader, CommandType commandType) {

    }

    @Override
    public void onLoadTag(ATRfidReader atRfidReader, String s) {

    }

    @Override
    public void onDebugMessage(ATRfidReader atRfidReader, String s) {

    }

    @Override
    public void onDetactBarcode(ATRfidReader atRfidReader, BarcodeType barcodeType, String s, String s1) {

    }

    @Override
    public void onRemoteKeyStateChanged(ATRfidReader atRfidReader, RemoteKeyState remoteKeyState) {

    }


    private void askBluetoothPermission() {
        BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth not supported", Toast.LENGTH_SHORT).show();
            return;
        }
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(this, android.Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{
                            android.Manifest.permission.ACCESS_FINE_LOCATION,
                            android.Manifest.permission.BLUETOOTH_CONNECT
                    }, 101);
        } else {
            if (!bluetoothAdapter.isEnabled()) {
                Toast.makeText(this, "Bluetooth is disabled", Toast.LENGTH_SHORT).show();

                // Optionally ask user to enable it
                Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);

                (this).startActivityForResult(enableBtIntent, 100);
            } else {
                Toast.makeText(this, "Bluetooth is enabled", Toast.LENGTH_SHORT).show();
                initATRfidReader();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        switch (requestCode) {
            case ATRfidManager.REQUEST_DEVICE_LIST:
            case ATRfidManager.REQUEST_BLE_DEVICE_LIST:
            case ATRfidManager.REQUEST_ENABLE_BLUETOOTH:
                ATRfidManager.onActivityResult(requestCode, resultCode,
                        data);
                if ((requestCode == ATRfidManager.REQUEST_DEVICE_LIST
                        || requestCode ==
                        ATRfidManager.REQUEST_BLE_DEVICE_LIST) && resultCode == Activity.RESULT_OK) {

Toast.makeText(MainActivity.this,"CONNECTEDDD",Toast.LENGTH_LONG).show();
                }
                break;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    public void observer(){
        viewModel.getList().observe(this,l->{
            ListAdapter adapter = new ListAdapter(this, R.layout.list_line,l);
            binding.tagList.setAdapter(adapter);
        });
    }
}