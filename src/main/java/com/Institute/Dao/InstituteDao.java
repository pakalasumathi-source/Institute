package com.Institute.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Repository.InstituteRepository;
import java.util.List;

@Repository
public class InstituteDao {
	@Autowired
	InstituteRepository Ir;
	public String postvalue(@RequestBody List<InstituteEntity> a)
	{
		Ir.saveAll(a);
		return "saved successfully";
	}
	public List<InstituteEntity> getvalue()
	{
		return Ir.findAll();
	}
	public Integer getmax()
	{
		return Ir.getmax();
	}
	public List<InstituteEntity> getfee(Integer a)
	{
		return Ir.getfee(a);
	}
	public List<String> getname()
	{
		return Ir.getname();
	}
	public List<InstituteEntity> get()
	{
		return Ir.get();
	}
	public List<String> getbet(Integer a,Integer b)
	{
		return Ir.getbet(a,b);
	}
	public Integer getavg()
	{
		return Ir.getavg();
	}
	public List<InstituteEntity> getF(String a)
	{
		return Ir.getF(a);
	}
	public List<InstituteEntity> getN(Integer a)
	{
		return Ir.getN(a);
	}
}
