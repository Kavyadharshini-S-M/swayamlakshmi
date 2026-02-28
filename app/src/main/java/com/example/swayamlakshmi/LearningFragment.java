package com.example.swayamlakshmi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class LearningFragment extends Fragment {

    private RecyclerView rvLearningContent;
    private LearningAdapter adapter;
    private List<LearningContent> contentList = new ArrayList<>();
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_learning, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        rvLearningContent = view.findViewById(R.id.rv_learning_content);
        rvLearningContent.setLayoutManager(new LinearLayoutManager(getContext()));
        
        adapter = new LearningAdapter(contentList);
        rvLearningContent.setAdapter(adapter);

        loadLearningContent();
    }

    private void loadLearningContent() {
        db.collection("learning_content")
                .whereEqualTo("language", "en") // Can be dynamic based on user preference
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    contentList.clear();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        LearningContent content = document.toObject(LearningContent.class);
                        contentList.add(content);
                    }
                    if (contentList.isEmpty()) {
                        addSampleContent();
                    } else {
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    private void addSampleContent() {
        contentList.add(new LearningContent("What is saving?", "Saving is the money you keep aside for future use. For SHG members, saving ₹100 every month can help in times of need.", "Savings", "en"));
        contentList.add(new LearningContent("How interest works", "When you borrow money, you pay a small fee called interest. SHG loans have lower interest than local moneylenders.", "Loans", "en"));
        contentList.add(new LearningContent("Budgeting Basics", "Write down all your expenses for a month. This helps you see where you can save money.", "Budgeting", "en"));
        adapter.notifyDataSetChanged();
        
        // Optionally save these to Firestore for future
        for (LearningContent c : contentList) {
            db.collection("learning_content").add(c);
        }
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        boolean translator;
        if (translator != null) {
            translator.close();
            translator = null; // Important: set to null
        }
    }
}
