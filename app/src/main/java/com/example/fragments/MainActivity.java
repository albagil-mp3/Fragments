package com.example.fragments;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Cargar el Fragment1 por defecto al iniciar la aplicación
        if (savedInstanceState == null) {
            loadFragment(new Fragment1());
        }
    }

    // Metodo público para cambiar fragmentos
    public void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        // Añadir animaciones de slide
        fragmentTransaction.setCustomAnimations(
            R.anim.slide_in_right,  // enter: el nuevo fragmento entra desde la derecha
            R.anim.slide_out_left,  // exit: el fragmento actual sale hacia la izquierda
            R.anim.slide_in_left,   // popEnter: al volver atrás, entra desde la izquierda
            R.anim.slide_out_right  // popExit: al volver atrás, sale hacia la derecha
        );

        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }
}

