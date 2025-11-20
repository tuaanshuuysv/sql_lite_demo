package com.example.storageandsqlite;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class NotesAdapter extends BaseAdapter {

    private NotesActivity context;
    private int layout;
    private List<NotesModel> noteList;

    public NotesAdapter(NotesActivity context, int layout, List<NotesModel> noteList) {
        this.context = context;
        this.layout = layout;
        this.noteList = noteList;
    }

    @Override
    public int getCount() {
        return noteList.size();
    }

    @Override
    public Object getItem(int position) {
        return noteList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return noteList.get(position).getIdNote();
    }

    private static class ViewHolder {
        TextView txtName;
        ImageView imgEdit, imgDelete;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(layout, parent, false);
            holder = new ViewHolder();
            holder.txtName = convertView.findViewById(R.id.txtNoteName);
            holder.imgEdit = convertView.findViewById(R.id.imgEdit);
            holder.imgDelete = convertView.findViewById(R.id.imgDelete);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        NotesModel notes = noteList.get(position);
        holder.txtName.setText(notes.getNameNote());

        holder.imgEdit.setOnClickListener(v ->
                context.showUpdateDialog(notes.getIdNote(), notes.getNameNote()));

        holder.imgDelete.setOnClickListener(v ->
                context.showDeleteDialog(notes.getIdNote(), notes.getNameNote()));

        return convertView;
    }
}
