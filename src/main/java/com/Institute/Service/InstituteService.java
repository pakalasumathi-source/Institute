package com.Institute.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Institute.Dao.InstituteDao;
import com.Institute.Entity.InstituteEntity;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstituteService {
	@Autowired
	InstituteDao Id;
	public String postvalue(@RequestBody List<InstituteEntity> a)
	{
		return Id.postvalue(a);
	}
	public List<InstituteEntity> getvalue()
	{
		return Id.getvalue();
	}
	public int getMax()
	{
		List<InstituteEntity> x=Id.getvalue();
		return x.stream().map(y->y.getFees()).max(Comparable::compareTo).get();
	}
	public InstituteEntity getD()
	{
		List<InstituteEntity> x=Id.getvalue();
		return x.stream().max(Comparator.comparing(InstituteEntity::getFees)).get();
	}
	public List<String> name ()
	{
		List<InstituteEntity> x=Id.getvalue();
		return x.stream().map(y->y.getName()).sorted().collect(Collectors.toList());	
	}
	public Long count()
	{
		List<InstituteEntity> x=Id.getvalue();
		return x.stream().map(y->y.getLocation()).count();
	}
	public List<Integer> print()
	{
		List<InstituteEntity> x=Id.getvalue();
		return x.stream().map(y->y.getFees()).distinct().sorted().collect(Collectors.toList());
	}
	public Integer getmax()
	{
		return Id.getmax(); 
	}
	public List<InstituteEntity> getfee(Integer a)
	{
		return Id.getfee(a);
	}
	public List<String> getname()
	{
		return Id.getname();
	}
	public List<InstituteEntity> get()
	{
		return Id.get();
	}
	public List<String> getbet(Integer a,Integer b)
	{
		return Id.getbet(a,b);
	}
	public Integer getavg()
	{
		return Id.getavg();
	}
	public List<InstituteEntity> getF(String a)
	{
		return Id.getF(a);
	}
	public List<InstituteEntity> getN(Integer a)
	{
		return Id.getN(a);
	}
}
