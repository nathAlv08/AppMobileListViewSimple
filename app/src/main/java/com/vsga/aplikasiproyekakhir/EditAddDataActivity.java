package com.vsga.aplikasiproyekakhir;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.vsga.aplikasiproyekakhir.helper.DataBaseHelper;

public class EditAddDataActivity extends AppCompatActivity {
    private DataBaseHelper helper;
    private EditText txtName, txtAddress;
    private String id, name, address;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_add_data);
        txtName = findViewById(R.id.inputNama);
        txtAddress = findViewById(R.id.inputAlamat);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            id = extras.getString("id");
            name = extras.getString("name");
            address = extras.getString("address");

            txtName.setText(name);
            txtAddress.setText(address);
        }

        Button btn_submit = findViewById(R.id.btnSubmit);
        Button btn_cancel = findViewById(R.id.btnCancel);
        helper = new DataBaseHelper(this);

        btn_submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (id != null)
                    edit();
                else
                    save();
            }
        });

        btn_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });



    }

    private void save() {
        name = txtName.getText().toString();
        address = txtAddress.getText().toString();
        if (name.equals("") || address.equals("")) {
            Toast.makeText(this, "Name atau address tidak boleh kosong", Toast.LENGTH_SHORT).show();
        } else {
            long rowId = helper.insert(name, address);
            if (rowId == -1) {
                Toast.makeText(this, "Insert gagal", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Insert berhasil", Toast.LENGTH_SHORT).show();
                blank();
            }
        }
    }

    private void blank() {
        txtName.setText(null);
        txtAddress.setText(null);
    }

    private void edit() {
        if (name.equals("") || address.equals("")) {
            Toast.makeText(this, "Name atau address tidak boleh kosong", Toast.LENGTH_SHORT).show();
        } else {
            String newName = txtName.getText().toString();
            String newAddress = txtAddress.getText().toString();
            long rowAffected = helper.update(Integer.parseInt(id), newName, newAddress);
            if (rowAffected <= 0) {
                Toast.makeText(this, "Update gagal", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Update berhasil", Toast.LENGTH_SHORT).show();
            }
        }
    }
}