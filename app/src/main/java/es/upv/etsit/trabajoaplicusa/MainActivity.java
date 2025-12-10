package es.upv.etsit.trabajoaplicusa;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Botones botones;

    public enum ESTADOS {INIC, NUMERO, OPERACION}

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Enlazamos el TextView del display y creamos la lógica de botones
        /* TextView para escribir resultados y operandos en pantalla */
        TextView display = findViewById(R.id.display);
        TextView historial = findViewById(R.id.historial);
        botones = new Botones(display, historial);  // se encarga de toda la lógica de lso botones
    }

    public void alPulsarTecla(View tecla) { //Metodo que llama la lógica modular cuando se pulsa una tecla en la calculadora
        botones.alPulsarTecla(tecla);
    }
}