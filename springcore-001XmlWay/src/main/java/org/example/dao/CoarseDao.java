package org.example.dao;
import lombok.NoArgsConstructor;
import org.example.model.Coarse;
import java.util.List;
@NoArgsConstructor
public class CoarseDao
{
    public void addCoarse(Coarse coarse) {
        System.out.println("coarse added");
    }
    public void editCoarse(Coarse coarse){
        System.out.println("coarse edited");
    }
    public void deleteCoarse(Coarse coarse){
        System.out.println("coarse deleted");
    }
    public Coarse getCoarse(int id)
    {
        System.out.println("coarse retrieved");
        return null;
    }
    public List<Coarse> getAllCoarses(){
        System.out.println("coarses retrieved");
        return null;
    }

}
