package cl.unab.evaluacionm4_libros;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class BooksFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_books, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1) Mornings in Jenin — Susan Abulhawa
        View btn1 = view.findViewById(R.id.btn_more_1);
        if (btn1 != null) {
            btn1.setOnClickListener(v -> {
                Bundle args = new Bundle();
                args.putString("title",  "Mornings in Jenin");
                args.putString("author", "Susan Abulhawa");
                args.putString("year",   "2010");          // (edición en inglés; puede variar por país)
                args.putString("type",   "Novela");
                args.putString("desc",
                        "Historia de la familia Abulheja desde 1948: desplazamiento, pérdida de tierras, vida en campos de refugiados y resiliencia del pueblo palestino a lo largo de generaciones.");
                args.putInt("imageRes", R.drawable.mornings_in_jenin);
                Navigation.findNavController(v).navigate(R.id.action_books_to_detail, args);
            });
        }

        // 2) I Saw Ramallah — Mourid Barghouti
        View btn2 = view.findViewById(R.id.btn_more_2);
        if (btn2 != null) {
            btn2.setOnClickListener(v -> {
                Bundle args = new Bundle();
                args.putString("title",  "I Saw Ramallah");
                args.putString("author", "Mourid Barghouti");
                args.putString("year",   "2001");          // (traducción al inglés; original árabe 1997)
                args.putString("type",   "Memorias");
                args.putString("desc",
                        "Regreso del poeta a su tierra tras décadas de exilio: una mirada íntima y poética sobre la ocupación, la nostalgia y la pérdida del hogar.");
                args.putInt("imageRes", R.drawable.isaw_ramallah);
                Navigation.findNavController(v).navigate(R.id.action_books_to_detail, args);
            });
        }

        // 3) The Way to the Spring — Ben Ehrenreich
        View btn3 = view.findViewById(R.id.btn_more_3);
        if (btn3 != null) {
            btn3.setOnClickListener(v -> {
                Bundle args = new Bundle();
                args.putString("title",  "The Way to the Spring: Life and Death in Palestine");
                args.putString("author", "Ben Ehrenreich");
                args.putString("year",   "2016");
                args.putString("type",   "Crónica periodística");
                args.putString("desc",
                        "Reporte de campo sobre la vida en Cisjordania y Gaza: bloqueos, violencia cotidiana e historias de resistencia, retratadas con crudeza y humanidad.");
                args.putInt("imageRes", R.drawable.the_way_to_the_spring);
                Navigation.findNavController(v).navigate(R.id.action_books_to_detail, args);
            });
        }
    }
}
