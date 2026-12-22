package jp.ac.jec.a16miniguide;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

        var recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        var entries = new GuideEntry[] {
                new GuideEntry(R.mipmap.entry_01, "クロワッサン", "サクサクしていて美味しい"),
                new GuideEntry(R.mipmap.entry_02, "メロンパン", "甘くて美味しい"),
                new GuideEntry(R.mipmap.entry_03, "食パン", "ふわふわしていて美味しい"),
                new GuideEntry(R.mipmap.entry_04,"ベーグル","シンプルで美味しい"),
                new GuideEntry(R.mipmap.entry_05,"シナモンロール","シナモンと上の砂糖が美味しい")
        };
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new GuideAdapter(entries));
    }
}