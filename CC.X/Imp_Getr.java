package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.UI.ConsOl;
import CC.Util.SEkr;
import static java.lang.System.out;
import java.util.List;

/**Gets, by seeking through the inheritance structure.*/
public interface Imp_Getr<ValU> extends SEkr.Chek_1st<Class,ValU>
{
	Clas_Rap Class=Init_StRt(Imp_Getr.class
		,Class.class
	);/*Dep ?done*/

	default ValU Print_Imp(Class Clas)
	{
		return ConsOl.Print_IndX_LIn(2,Clas_Rap.Dlimitr.NAm(Clas.getName()),':',
//			Get(
				Clas
//			)
		);
	}

	default void Get_Imp_Par_Inheritd(Class Clas,List<ValU> List)
	{
		while(Clas!=null)
		{
			Clas=Clas.getSuperclass();
			if(Get_For(Clas,List))
			{return;}
		}
		out.println("No par imp");
	}
		default void Get_Imp_Par(Class Clas,List<ValU> List)
		{
			if(!Get_For(Clas,List))
			{Get_Imp_Par_Inheritd(Clas,List);}
		}
	default void Get_Imp_Intrfac(Class Clas,List<ValU> List)
	{
		if(!Get_For(Clas,List))
		{
			out.println("No imp from "+Clas.getName());
			Get_Imp_Intrfac_Inheritd(Clas,List);
		}
	}
		default void Get_Imp_Intrfac_Inheritd(Class Clas,List<ValU> List)
		{
			for(Class Intrfac:Clas.getInterfaces())
			{Get_Imp_Intrfac(Intrfac,List);}
		}
	@Override
	default void Get_For_Othr(Class Clas,List<ValU> List)
	{
		Get_Imp_Par_Inheritd(Clas.getSuperclass(),List);
		Get_Imp_Intrfac_Inheritd(Clas,List);
	}
}