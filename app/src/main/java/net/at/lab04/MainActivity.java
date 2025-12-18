package net.at.lab04;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

import net.at.lab04.fragment.ListFragment;
import net.at.lab04.fragment.StudentFragment;
import net.at.lab04.model.Student;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements OnStudentClick {

    private FragmentTransaction fragmentTransaction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView4, new ListFragment(), "listFragment")
                .commit();
    }

    @Override
    public void onClick(@NotNull Student student) {
        Bundle bundle = new Bundle();
        bundle.putString("name", student.getName());
        bundle.putInt("skips", student.getSkipped());
        bundle.putInt("labs", student.getLabs());
        StudentFragment studentFragment = new StudentFragment();
        studentFragment.setArguments(bundle);

        int orientation = getResources().getConfiguration().orientation;

        getSupportFragmentManager()
                .beginTransaction()
                .replace(orientation == Configuration.ORIENTATION_PORTRAIT ? R.id.fragmentContainerView4 : R.id.fragmentContainerView,
                        studentFragment, "studentFragment")
                .addToBackStack(null)
                .commit();
    }
}