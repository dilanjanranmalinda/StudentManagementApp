package com.example.studentmanagementapp;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.MyViewHolder> {

    ArrayList<Student> list;

    public StudentAdapter(ArrayList<Student> list){
        this.list = list;
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        TextView name, course, phone;
        Button btnDelete;
        public MyViewHolder(View itemView){
            super(itemView);

            name = itemView.findViewById(R.id.tvName);
            course = itemView.findViewById(R.id.tvCourse);
            phone = itemView.findViewById(R.id.tvPhone);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.student_item,parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        Student student = list.get(position);

        holder.name.setText(list.get(position).getName());
        holder.course.setText(list.get(position).getCourse());
        holder.phone.getText();
        holder.btnDelete.setOnClickListener(view -> {

            FirebaseDatabase.getInstance()
                    .getReference("Students")
                    .child(student.getId())
                    .removeValue();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
