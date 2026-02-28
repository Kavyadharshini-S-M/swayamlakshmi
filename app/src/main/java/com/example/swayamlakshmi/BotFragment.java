package com.example.swayamlakshmi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BotFragment extends Fragment {

    private RecyclerView rvBotChat;
    private EditText etBotMessage;
    private ImageButton btnBotSend;
    private ChatAdapter adapter;
    private List<ChatMessage> messageList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bot, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvBotChat = view.findViewById(R.id.rv_bot_chat);
        etBotMessage = view.findViewById(R.id.et_bot_message);
        btnBotSend = view.findViewById(R.id.btn_bot_send);

        adapter = new ChatAdapter(messageList);
        rvBotChat.setLayoutManager(new LinearLayoutManager(getContext()));
        rvBotChat.setAdapter(adapter);

        // Initial greeting
        addBotMessage("Namaste! I am Lakshmi, your SHG assistant. How can I help you today? You can ask me about savings, loans, or business ideas.");

        btnBotSend.setOnClickListener(v -> {
            String text = etBotMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                addUserMessage(text);
                etBotMessage.setText("");
                processAiResponse(text.toLowerCase());
            }
        });
    }

    private void addUserMessage(String text) {
        messageList.add(new ChatMessage(text, "user"));
        adapter.notifyItemInserted(messageList.size() - 1);
        rvBotChat.scrollToPosition(messageList.size() - 1);
    }

    private void addBotMessage(String text) {
        messageList.add(new ChatMessage(text, "bot"));
        adapter.notifyItemInserted(messageList.size() - 1);
        rvBotChat.scrollToPosition(messageList.size() - 1);
    }

    private void processAiResponse(String query) {
        // Mock AI logic for Lakshmi Bot
        String response;
        if (query.contains("saving")) {
            response = "Savings are very important! Regular savings in your SHG help you get loans easily and build a secure future for your family.";
        } else if (query.contains("loan")) {
            response = "You can apply for a loan through your SHG. Our interest rates are much lower than moneylenders. Talk to your SHG Admin for the application form.";
        } else if (query.contains("business") || query.contains("work")) {
            response = "That's great! Many SHG women start businesses like tailoring, pickle making, or poultry farming. Would you like to see some business ideas in the Learning section?";
        } else if (query.contains("budget")) {
            response = "Budgeting means tracking where your money goes. Try to spend less than you earn and always save a small part first.";
        } else if (query.contains("interest")) {
            response = "Interest is the cost of borrowing. In SHGs, the interest you pay often goes back into the group's common fund, benefiting everyone!";
        } else {
            response = "I'm still learning! But I can tell you that being part of an SHG is a great step toward financial freedom. Can I help with something specific like savings or loans?";
        }

        // Add a small delay to simulate thinking
        rvBotChat.postDelayed(() -> addBotMessage(response), 1000);
    }
}
