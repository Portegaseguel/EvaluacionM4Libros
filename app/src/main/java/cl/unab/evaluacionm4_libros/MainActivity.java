package cl.unab.evaluacionm4_libros;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import cl.unab.evaluacionm4_libros.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private AppBarConfiguration appBarConfig;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Usamos el toolbar como ActionBar
        setSupportActionBar(binding.topAppBar);
        if (getSupportActionBar() != null) {
            // OCULTA EL TÍTULO EN TODAS LAS PANTALLAS
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        NavHostFragment navHost = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host);
        NavController navController = navHost.getNavController();

        // Top-level: no mostrar botón atrás en estas tres
        appBarConfig = new AppBarConfiguration.Builder(
                R.id.homeFragment, R.id.booksFragment, R.id.creditsFragment
        ).build();

        // Maneja el botón Atrás automáticamente (sin títulos)
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfig);

        // Bottom navigation
        NavigationUI.setupWithNavController(binding.bottomNav, navController);
    }

    @Override public boolean onSupportNavigateUp() {
        NavHostFragment navHost = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host);
        return navHost.getNavController().navigateUp() || super.onSupportNavigateUp();
    }
}
