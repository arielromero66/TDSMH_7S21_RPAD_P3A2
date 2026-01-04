package mx.edu.tesoem.isc.tdsmh_7s21_rpad_p3a2;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TabHost;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {

    TabHost tabtab;

    Button saludar;

    Spinner sppapas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tabtab = findViewById(R.id.tabtab);
        tabtab.setup();

        saludar = findViewById(R.id.saludars);
        sppapas = findViewById(R.id.sppapass);

        TabHost.TabSpec tab1 = tabtab.newTabSpec("tab1");
        TabHost.TabSpec tab2 = tabtab.newTabSpec("tab2");
        TabHost.TabSpec tab3 = tabtab.newTabSpec("tab3");

        tab1.setIndicator("Saludo");
        tab1.setContent(R.id.tab1);

        tab2.setIndicator("Paises");
        tab2.setContent(R.id.tab2);

        tab3.setIndicator("Datos");
        tab3.setContent(R.id.tab3);

        tabtab.addTab(tab1);
        tabtab.addTab(tab2);
        tabtab.addTab(tab3);

        saludar.setOnClickListener(view ->
                Toast.makeText(this, "HOLA, BIENBENIDO!", Toast.LENGTH_SHORT).show()
        );


        String[] paises = {"CANADA", "VENECIA", "MEXICO", "INGLATERRA", "KOREA DEL NORTE"};

        ArrayAdapter<String> Adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,paises);
        Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sppapas.setAdapter(Adapter);


        sppapas.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        sppapas.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long l) {
                String seleccion = paises[position];
                Toast.makeText(PrincipalActivity.this, "Seleccionaste "+seleccion, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        tabtab.setOnTabChangedListener(tabId -> {
            if (tabId.equals("tab3")){
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.tab3, new BlankFragment())
                        .commit();
            }
        });




    }


}