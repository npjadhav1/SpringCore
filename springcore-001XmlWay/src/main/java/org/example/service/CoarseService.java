package org.example.service;

import lombok.NoArgsConstructor;
import org.example.dao.CoarseDao;
import org.example.model.Coarse;

import java.util.List;
@NoArgsConstructor
public class CoarseService
{
    private CoarseDao coarseDao;

    public void addCoarse(Coarse coarse) {
        coarseDao.addCoarse(coarse);
    }
    public void editCoarse(Coarse coarse){
        coarseDao.editCoarse(coarse);
    }
    public void deleteCoarse(Coarse coarse){
        coarseDao.deleteCoarse(coarse);
    }
    public Coarse getCoarse(int id)
    {
        return coarseDao.getCoarse(id);
    }
    public List<Coarse> getAllCoarses(){
        return coarseDao.getAllCoarses();
    }
}
