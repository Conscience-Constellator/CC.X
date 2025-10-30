package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Branch_Act.Fun.Clas_Fun;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Branch_Act.OTW.Clas_Act_Abs;

public abstract class Dyn_Set<Typ extends Fun_Set_Rap> implements Clas_Act_Abs<Typ>
{
	/*
	public static final Clas_Rap Class=Init_StRt(Dyn_Set.class,
		Class.class);
	/*Dep ?done*/

	public Clas_Fun<?>[] Fung;

	public Dyn_Set(Typ Dfalt,Typ Point_ArA,Object[] Set_List,Clas_Fun<?>[] Fung)
	{
//		super(Dfalt,Point_ArA,Set_List);
		this.Fung=Fung;
	}
		public Dyn_Set(Typ Dfalt,Object[] Set_List,Clas_Fun<?>[] Fung){this(Dfalt,Dfalt,Set_List,Fung);}
	public Dyn_Set()
	{}

//	static{Init_Nd(Dyn_Set.class);}
}