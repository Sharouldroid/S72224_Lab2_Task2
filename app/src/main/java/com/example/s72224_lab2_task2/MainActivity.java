package com.example.s72224_lab2_task2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 1) Declare view references
    private ImageView imgLogo;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2) Initialize references using findViewById
        imgLogo = findViewById(R.id.imgLogo);
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // 3) Spinner adapter
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.countries, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);

        // Hide spinner initially
        spnCountry.setVisibility(View.GONE);

        // 4) Disable Submit initially
        btnSubmit.setEnabled(false);

        // 5) Enable button only if name has ≥ 3 chars
        edtName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnSubmit.setEnabled(s.length() >= 3);
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 6) Preset male & image
        //rbMale.setChecked(true);
        //imgLogo.setImageResource(R.drawable.male_logo); // Replace with actual male image name

        // 7) React to gender change
        rgGender.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMale) {
                imgLogo.setImageResource(R.drawable.male_logo);
            } else if (checkedId == R.id.rbFemale) {
                imgLogo.setImageResource(R.drawable.female_logopng);
            }
        });

        // 8) Show/hide spinner based on checkbox
        cbNewsletter.setOnCheckedChangeListener((buttonView, isChecked) -> {
            spnCountry.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        // 9) Change image based on spinner selection
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String country = parent.getItemAtPosition(position).toString();
                switch (country) {
                    case "Malaysia":
                        imgLogo.setImageResource(R.drawable.malay_logo);
                        break;
                    case "Indonesia":
                        imgLogo.setImageResource(R.drawable.indon_logo);
                        break;
                    case "Singapore":
                        imgLogo.setImageResource(R.drawable.singapore_logo);
                        break;
                    case "Thailand":
                        imgLogo.setImageResource(R.drawable.thailand_logo);
                        break;
                    case "Brunei":
                        imgLogo.setImageResource(R.drawable.brunei_logo);
                        break;
                    default:
                        imgLogo.setImageResource(R.drawable.ic_logo);
                        break;
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // 10) Button click listener
        btnSubmit.setOnClickListener(view -> handleSubmit());
    }

    private void handleSubmit() {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            edtName.setError("Name required");
            edtName.requestFocus();
            return;
        }

        // Check gender
        int selectedId = rgGender.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return;
        }

        String gender = (selectedId == R.id.rbMale) ? "Male" : "Female";
        boolean wantsNewsletter = cbNewsletter.isChecked();
        boolean notifyEnabled = switchNotify.isChecked();
        String country = spnCountry.getSelectedItem().toString();

        String summary = "Name: " + name + "\nGender: " + gender +
                "\nCountry: " + country + "\nNewsletter: " + (wantsNewsletter ? "Yes" : "No") +
                "\nNotifications: " + (notifyEnabled ? "On" : "Off");

        txtResult.setText(summary);
        Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
    }
}
