//package com.model;
//
//public class Batch {
//
//	 private int id;
//	    private String name;
//
//	    public Batch() {}
//
//	    public Batch(int id, String name) {
//	        this.id = id;
//	        this.name = name;
//	    }
//
//	    public Batch(String name) {
//	        this.name = name;
//	    }
//
//	    public int getId() {
//	        return id;
//	    }
//
//	    public void setId(int id) {
//	        this.id = id;
//	    }
//
//	    public String getName() {
//	        return name;
//	    }
//
//	    public void setName(String name) {
//	        this.name = name;
//	    }
//
//	    @Override
//	    public String toString() {
//	        return "Batch [id=" + id + ", name=" + name + "]";
//	    }
//	
//}


package com.model;

public class Batch {

    private int id;
    private String name;

    public Batch() {}

    public Batch(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Batch(String name) {
        this.name = name;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "Batch [id=" + id + ", name=" + name + "]";
    }
}

