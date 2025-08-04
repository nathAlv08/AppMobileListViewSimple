package com.vsga.aplikasiproyekakhir;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import com.vsga.aplikasiproyekakhir.adapter.adapter;
import com.vsga.aplikasiproyekakhir.helper.DataBaseHelper;
import com.vsga.aplikasiproyekakhir.model.data;

import java.util.ArrayList;
import java.util.HashMap;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {
    FloatingActionButton floatingActionButton;
    ListView listAlamat;
    private adapter adapter;
    private DataBaseHelper helper;
    private ArrayList<data> itemList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        floatingActionButton = findViewById(R.id.fab);

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (MainActivity.this, EditAddDataActivity.class);
                startActivity(intent);
            }
        });
        helper = new DataBaseHelper(this);
        listAlamat = findViewById(R.id.ListAlamat);
        adapter = new adapter(itemList);
        listAlamat.setAdapter(adapter);
        listAlamat.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                //dapatkan data yang di-klik
                final String id = itemList.get(i).getId();
                final String name = itemList.get(i).getName();
                final String address = itemList.get(i).getAddress();

                final CharSequence[] dialogItem = {"Edit","Hapus"};
                new AlertDialog.Builder(MainActivity.this)
                        .setCancelable(true)
                        .setItems(dialogItem, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                switch (i){
                                    case 0:
                                        Intent intent = new Intent(MainActivity.this,EditAddDataActivity.class);
                                        intent.putExtra("id",id);
                                        intent.putExtra("name",name);
                                        intent.putExtra("address",address);
                                        startActivity(intent);
                                        break;
                                    case 1:
                                        int rowAffected = helper.delete(Integer.parseInt(id));
                                        if(rowAffected > 0){
                                            Toast.makeText(MainActivity.this,
                                                    "Deleted Success",
                                                    Toast.LENGTH_SHORT).show();
                                        }else{
                                            Toast.makeText(MainActivity.this,
                                                    "Delete Failed",
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                        itemList.clear();
                                        getAllData();
                                        break;
                                }
                            }
                        }).show();

                return true;
            }
        });

    }
    private void getAllData(){
        ArrayList<HashMap<String, String>> row = helper.getAllData();
        for(int i=0; i<row.size(); i++){
            String id = row.get(i).get("id");
            String name = row.get(i).get("name");
            String address = row.get(i).get("address");

            data data = new data(id,name,address);
            itemList.add(data);
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        itemList.clear();
        getAllData();
    }
}