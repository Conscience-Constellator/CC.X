package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif;

import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Meth_Rap.Try_Get_Meth;

public class Meth_Sig
{
	/*
	public static final Clas_Rap Class=Init_StRt(Meth_Sig.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public String Clas,NAm;
	public String[] PRg;

	public Method Get()
	{return Try_Get_Meth(Try_For_NAm(Clas),NAm,PRg);}

	public Meth_Sig(String Clas,String NAm,String... PRg)
	{
		this.Clas=Clas;
		this.NAm=NAm;
		this.PRg=PRg;
	}
	public Meth_Sig()
	{}

	public static Map<String,ArrayList<Object>> PRg_List=new HashMap<>();
		public static void Ad_PRg(String PRg){PRg_List.put(PRg,new ArrayList<>());}
			public static void Ad_PRg(Class<?>[] List){PRg_List.put(RIt_Clas(List),new ArrayList<>());}
		public static void Ad_PR_Havr(String PR,Object P){PRg_List.get(PR).add(P);}
			public static void Ad_PR_Havr(Executable Xec){Ad_Par_Havr_(RIt_Clas(Xec.getParameterTypes()),Xec);}
		public static void Ad_PR_Havr_(String PRg,Object Havr)
		{
			if(!PRg_List.containsKey(PRg))
			{Ad_PRg(PRg);}
			Ad_PR_Havr(PRg,Havr);
		}
			public static void Ad_PR_Havr_(Class<?>[] PRg,Object Havr)
			{Ad_PR_Havr_(RIt_Clas(PRg),Havr);}

//	static{Init_Nd(Meth_Sig.class);}
}