package com.example.attendenceapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> studentList;
    private List<Student> filteredList;

    public StudentAdapter(List<Student> studentList) {
        this.studentList = studentList;
        this.filteredList = new ArrayList<>(studentList);
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = filteredList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvRoll.setText("Roll: " + student.getRollNumber());
        holder.tvClass.setText("Class: " + student.getClassName());
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public void filter(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(studentList);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            for (Student student : studentList) {
                if (student.getName().toLowerCase().contains(lowerCaseQuery) ||
                        student.getRollNumber().toLowerCase().contains(lowerCaseQuery)) {
                    filteredList.add(student);
                }
            }
        }
        notifyDataSetChanged();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRoll, tvClass;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvStudentName);
            tvRoll = itemView.findViewById(R.id.tvRollNumber);
            tvClass = itemView.findViewById(R.id.tvClassName);
        }
    }
}
