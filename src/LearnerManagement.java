public class LearnerManagement {
    /*Create a Node.js learner or Java learner and assign them to the corresponding cohort.
Each learner should have:
A unique identifier and name
Experience points (XP) specific to their course
Ability to calculate and display their XP
*/
    String id;
    String name;
    int xp;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    LearnerManagement(String id, String name, int xp){
        this.id=id;
        this.name=name;
        this.xp=xp;
    }

    void display(){
       System.out.println("Name:"+getName()+"getId:"+getId()+"getXp:"+getXp());

    }

}

class NodeJsLearner extends LearnerManagement {
    NodeJsLearner(String id, String name, int xp) {
        super(id, name, xp);

    }
}

class JavaLearner extends LearnerManagement{
    JavaLearner(String id,String name,int xp){
        super(id, name, xp);
    }
}
