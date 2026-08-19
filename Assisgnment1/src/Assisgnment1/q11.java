
package Assisgnment1;

interface DatabaseOperations {
    void insert();
    void update();
    void delete();
    void select();
}

class MySQLDatabase implements DatabaseOperations {

    @Override
    public void insert() {
        System.out.println("MySQL insert operation");
    }

    @Override
    public void update() {
        System.out.println("MySQL update operation");
    }

    @Override
    public void delete() {
        System.out.println("MySQL delete operation");
    }

    @Override
    public void select() {
        System.out.println("MySQL select operation");
    }
}

class MongoDBDatabase implements DatabaseOperations {

    @Override
    public void insert() {
        System.out.println("MongoDB insert operation");
    }

    @Override
    public void update() {
        System.out.println("MongoDB update operation");
    }

    @Override
    public void delete() {
        System.out.println("MongoDB delete operation");
    }

    @Override
    public void select() {
        System.out.println("MongoDB select operation");
    }
}

public class q11 {
    public static void main(String[] args) {

        DatabaseOperations mysql = new MySQLDatabase();
        mysql.insert();
        mysql.update();
        mysql.delete();
        mysql.select();


        DatabaseOperations mongo = new MongoDBDatabase();
        mongo.insert();
        mongo.update();
        mongo.delete();
        mongo.select();
    }
}
