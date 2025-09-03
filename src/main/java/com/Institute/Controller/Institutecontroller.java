package com.Institute.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Service.InstituteService;

import java.util.List;

@RestController
@RequestMapping(value="/int/api")
public class Institutecontroller {
	@Autowired
	InstituteService Is;
	@PostMapping(value="/post")
	public String postvalue(@RequestBody List<InstituteEntity> a)
	{
		return Is.postvalue(a);
	}
	@GetMapping(value="/get")
	public List<InstituteEntity> getvalue()
	{
		return Is.getvalue();
	}
	@GetMapping(value="/getmax")
	public int getMax()
	{
		return Is.getMax();
	}
	@GetMapping(value="/max")
	public InstituteEntity getD()
	{
		return Is.getD();
	}
	@GetMapping(value="/sort")
	public List<String> name()
	{
		return Is.name();
	}
	@GetMapping(value="/sortl")
	public Long count()
	{
		return Is.count(); 
	}
	@GetMapping(value="/ascsort")
	public List<Integer> print()
	{
		return Is.print();
	}
	@GetMapping(value="getMaxFee")
	public Integer getmax()
	{
		return Is.getmax();
	}
	@GetMapping(value="/getFee/{a}")
	public List<InstituteEntity> getfee(@PathVariable Integer a)
	{
		return Is.getfee(a);
	}
	@GetMapping(value="/getName")
	public List<String> getname()
	{
		return Is.getname();
	}
	@GetMapping(value="/getloc")
	public List<InstituteEntity> get()
	{
		return Is.get();
	}
	@GetMapping(value="/get/{a}/{b}")
	public List<String> getbet(@PathVariable Integer a,@PathVariable Integer b)
	{
		return Is.getbet(a,b);
	}
	@GetMapping(value="/avg")
	public Integer getavg()
	{
		return Is.getavg();
	}
	@GetMapping(value="/getfees/{a}")
	public List<InstituteEntity> getF(@PathVariable String a)
	{
		return Is.getF(a);
	}
	@GetMapping(value="/getval/{a}")
	public List<InstituteEntity> getN(@PathVariable Integer a)
	{
		return Is.getN(a);
	}
}
