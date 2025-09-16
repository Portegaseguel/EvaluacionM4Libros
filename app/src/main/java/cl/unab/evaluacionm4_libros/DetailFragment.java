package cl.unab.evaluacionm4_libros;

import android.os.Bundle;
import android.view.*;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
    }

    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImageView iv   = view.findViewById(R.id.iv_cover);
        TextView t1    = view.findViewById(R.id.tv_title);
        TextView a1    = view.findViewById(R.id.tv_author);
        TextView y1    = view.findViewById(R.id.tv_year);
        TextView ty1   = view.findViewById(R.id.tv_type);
        TextView d1    = view.findViewById(R.id.tv_desc);

        Bundle args = getArguments();
        if (args != null) {
            t1.setText(args.getString("title", ""));
            a1.setText(args.getString("author", ""));
            y1.setText(args.getString("year", ""));
            ty1.setText(args.getString("type", ""));
            d1.setText(args.getString("desc", ""));
            int img = args.getInt("imageRes", 0);
            if (img != 0) iv.setImageResource(img);
        }
    }
}
