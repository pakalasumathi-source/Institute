package com.Institute.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Institute.Entity.InstituteEntity;
import java.util.List;

public interface InstituteRepository extends JpaRepository<InstituteEntity,Integer> 
{
	@Query(value="select max(fees) from `institute table`",nativeQuery=true)
	public Integer getmax();
    @Query(value="select* from `institute table` where fees=?",nativeQuery=true)
    public List<InstituteEntity> getfee(Integer a);
    @Query(value="select name from `institute table` where name like 'o%'",nativeQuery=true)
    public List<String> getname();
    @Query(value="select*from `institute table` where location like 'b%e'",nativeQuery=true)
    public List<InstituteEntity> get();
    @Query(value="select name from `institute table` where fees between ?1 and ?2",nativeQuery=true)
    public List<String> getbet(Integer a,Integer b);
    @Query(value="select avg(fees) from `institute table`",nativeQuery=true)
    public Integer getavg();
    @Query(value="select e from InstituteEntity e where e.name=?1")
    public List<InstituteEntity> getF(String a);
    @Query(value="select e from InstituteEntity e where e.fees=?1")
    public List<InstituteEntity> getN(Integer a);
}
