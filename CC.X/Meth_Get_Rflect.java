package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Meth_Rap.Try_Get_Meth;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Meth_Get;
import java.lang.reflect.Method;

public
	class Meth_Get_Rflect<Rsult>
	implements Meth_Get<Rsult>
{
	/*
	public static final Clas_Rap Class=Init_StRt(Meth_Get_Reflect.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public Class Clas;
	public String NAm;
	public Class[] PRg;

	@Override
	public Method Get_Meth()
	{return Try_Get_Meth(Clas,NAm,PRg);}

	public Meth_Get_Rflect(Class Clas,String NAm,Class[] PRg)
	{
		this.Clas=Clas;
		this.NAm=NAm;
		this.PRg=PRg;
	}
	public Meth_Get_Rflect()
	{}

//	static{Init_Nd(Meth_Get_Rflect.class);}
}