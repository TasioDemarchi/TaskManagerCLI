package org.core.model;

public record Task(Integer id, String descripction, boolean isActive) {

    public Task(int id, String description){
        this(id, description, false);
    }

    public Task markAsComplete(){
        return new Task(this.id, this.descripction, true);
    }

    public int compareTo(Task o){
        return Integer.compare(this.id, o.id());
    }
}
