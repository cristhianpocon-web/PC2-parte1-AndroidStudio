package com.example.appsumar; // Define el paquete al que pertenece la aplicación.
// CRISTHIAN POCON CMPA
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {

    // Variables que representan los campos donde el usuario
    // ingresará los dos números.
    private EditText et1;
    private EditText et2;

    // Variable que representa el TextView donde se mostrará el resultado.
    private TextView tv1;

    // Metodo que se ejecuta automáticamente cuando se inicia la actividad.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Conecta esta clase Java con el diseño XML llamado activity_main.
        setContentView(R.layout.activity_main);

        // Busca el primer EditText utilizando su ID del archivo XML.
        et1 = findViewById(R.id.et1);

        // Busca el segundo EditText utilizando su ID.
        et2 = findViewById(R.id.et2);

        // Busca el TextView donde se mostrará el resultado.
        tv1 = findViewById(R.id.tv1);
    }

    // ==========================================================
    // METODO PARA SUMAR
    // ==========================================================

    // Este metodo se ejecuta cuando el usuario presiona
    // el botón de suma.
    public void sumar(View view) {

        // Obtiene el contenido escrito en el primer EditText
        // y lo convierte en String.
        String valor1 = et1.getText().toString();

        // Obtiene el contenido escrito en el segundo EditText.
        String valor2 = et2.getText().toString();

        // Convierte el primer valor de String a número entero.
        int nro1 = Integer.parseInt(valor1);

        // Convierte el segundo valor de String a número entero.
        int nro2 = Integer.parseInt(valor2);

        // Realiza la suma de los dos números.
        int suma = nro1 + nro2;

        // Convierte el resultado de entero a String.
        String resu = String.valueOf(suma);

        // Muestra el resultado en el TextView.
        tv1.setText(resu);
    }

    // ==========================================================
    // METODO PARA RESTAR
    // ==========================================================

    // Este metodo se ejecuta cuando se presiona el botón de resta.
    public void resta(View view) {

        // Obtiene el valor del primer campo.
        String valor1 = et1.getText().toString();

        // Obtiene el valor del segundo campo.
        String valor2 = et2.getText().toString();

        // Convierte el primer valor a entero.
        int nro1 = Integer.parseInt(valor1);

        // Convierte el segundo valor a entero.
        int nro2 = Integer.parseInt(valor2);

        // Realiza la resta.
        int suma = nro1 - nro2;

        // Convierte el resultado a String.
        String resu = String.valueOf(suma);

        // Muestra el resultado en pantalla.
        tv1.setText(resu);
    }

    // Este metodo se ejecuta cuando se presiona el botón
    // de multiplicación.
    public void multi(View view) {

        // Obtiene el primer número.
        String valor1 = et1.getText().toString();

        // Obtiene el segundo número.
        String valor2 = et2.getText().toString();

        // Convierte el primer valor a entero.
        int nro1 = Integer.parseInt(valor1);

        // Convierte el segundo valor a entero.
        int nro2 = Integer.parseInt(valor2);

        // Multiplica los dos números.
        int suma = nro1 * nro2;

        // Convierte el resultado a String.
        String resu = String.valueOf(suma);

        // Muestra el resultado en el TextView.
        tv1.setText(resu);
    }


    // ==========================================================
    // METODO PARA DIVIDIR
    // ==========================================================

    // Este metodo se ejecuta cuando se presiona el botón
    // de división.
    public void division(View view) {

        // Obtiene el primer número.
        String valor1 = et1.getText().toString();

        // Obtiene el segundo número.
        String valor2 = et2.getText().toString();

        // Convierte el primer valor a entero.
        int nro1 = Integer.parseInt(valor1);

        // Convierte el segundo valor a entero.
        int nro2 = Integer.parseInt(valor2);

        // Realiza la división entre los dos números.
        int suma = nro1 / nro2;

        // Convierte el resultado a String.
        String resu = String.valueOf(suma);

        // Muestra el resultado en pantalla.
        tv1.setText(resu);
    }


    // ==========================================================
    // METODO PARA LIMPIAR
    // ==========================================================

    // Este metodo se ejecuta cuando se presiona el botón
    // de limpiar.
    public void limpiar(View view) {

        // Borra el contenido del primer campo.
        et1.setText("");

        // Borra el contenido del segundo campo.
        et2.setText("");

        // Borra el resultado mostrado.
        tv1.setText("");
    }

    // ==========================================================
    // METODO PARA SALIR
    // ==========================================================

    // Este metodo se ejecuta cuando se presiona el botón de salir.
    public void salir(View view) {

        // Finaliza la ejecución de la aplicación.
        System.exit(0);
    }
}