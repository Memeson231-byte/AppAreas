package pe.unc.paiii.appareas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import pe.unc.paiii.appareas.modelos.Circulo;
import pe.unc.paiii.appareas.modelos.Cuadrado;
import pe.unc.paiii.appareas.modelos.FiguraG;
import pe.unc.paiii.appareas.modelos.Rectangulo;
import pe.unc.paiii.appareas.modelos.Triangulo;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgFiguras;
    private EditText etAncho, etAlto;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Enlazar componentes del layout
        rgFiguras = findViewById(R.id.rgFiguras);
        etAncho = findViewById(R.id.etAncho);
        etAlto = findViewById(R.id.etAlto);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        // Evento del botón Calcular
        btnCalcular.setOnClickListener(v -> calcularAreaFigura());
    }

    private void calcularAreaFigura() {
        int idSeleccionado = rgFiguras.getCheckedRadioButtonId();
        if (idSeleccionado == -1) {
            Toast.makeText(this, "Seleccione una figura geométrica", Toast.LENGTH_SHORT).show();
            return;
        }

        String txtAncho = etAncho.getText().toString().trim();
        String txtAlto = etAlto.getText().toString().trim();

        // Validación HU-01: campos vacíos
        if (txtAncho.isEmpty() || txtAlto.isEmpty()) {
            Toast.makeText(this, "Complete los campos de ancho y alto", Toast.LENGTH_SHORT).show();
            return;
        }

        double ancho = Double.parseDouble(txtAncho);
        double alto = Double.parseDouble(txtAlto);

        // Validación HU-02: valores <= 0
        if (ancho <= 0 || alto <= 0) {
            Toast.makeText(this, "Los valores deben ser mayores a cero", Toast.LENGTH_SHORT).show();
            return;
        }

        // Polimorfismo con clase base FiguraG
        FiguraG figura = null;
        if (idSeleccionado == R.id.rbCuadrado) {
            figura = new Cuadrado(ancho, alto);
        } else if (idSeleccionado == R.id.rbRectangulo) {
            figura = new Rectangulo(ancho, alto);
        } else if (idSeleccionado == R.id.rbTriangulo) {
            figura = new Triangulo(ancho, alto);
        } else if (idSeleccionado == R.id.rbCirculo) {
            figura = new Circulo(ancho, alto);
        }

        if (figura != null) {
            double area = figura.calcularArea();
            if (area == -1) {
                tvResultado.setText("Área: Área no existe");
            } else {
                DecimalFormat df = new DecimalFormat("0.0#", new DecimalFormatSymbols(Locale.US));
                tvResultado.setText("Área: " + df.format(area));
            }
        }
    }
}