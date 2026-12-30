package com.myweb.fragmentexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnProfile = findViewById(R.id.btnProfile);
        Button btnFees = findViewById(R.id.btnFees);
        Button btnResult = findViewById(R.id.btnResult);

        btnFees.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Get the FragmentManager instance from the current Activity
                FragmentManager manager = getSupportFragmentManager();

                // 2. Start a new FragmentTransaction using the manager
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView2, FeesFragment.class, null) // 3. Replace the current fragment inside the given container with a new FeesFragment
                        .setReorderingAllowed(true) // 4. Allow reordering of fragment operations to optimize performance
                        .addToBackStack("name") // 5. Add this transaction to the back stack with a name
                        .commit();   // 6. Commit (apply) the transaction


            }
        });



        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Get the FragmentManager instance from the current Activity
                FragmentManager manager = getSupportFragmentManager();

                // 2. Start a new FragmentTransaction using the manager
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView2, ProfileFragment.class, null) // 3. Replace the current fragment inside the given container with a new FeesFragment
                        .setReorderingAllowed(true) // 4. Allow reordering of fragment operations to optimize performance
                        .addToBackStack("name") // 5. Add this transaction to the back stack with a name
                        .commit();   // 6. Commit (apply) the transaction
            }
        });

        btnResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Get the FragmentManager instance from the current Activity
                FragmentManager manager = getSupportFragmentManager();

                // 2. Start a new FragmentTransaction using the manager
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView2, ResultFragment.class, null) // 3. Replace the current fragment inside the given container with a new FeesFragment
                        .setReorderingAllowed(true) // 4. Allow reordering of fragment operations to optimize performance
                        .addToBackStack("name") // 5. Add this transaction to the back stack with a name
                        .commit();   // 6. Commit (apply) the transaction
            }
        });




        Button btnWeb = findViewById(R.id.btnWebPage);

        btnWeb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myInt = new Intent(MainActivity.this, showWebPage.class );
                startActivity(myInt);
            }
        });
    }
}