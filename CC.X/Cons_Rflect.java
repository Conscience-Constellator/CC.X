package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Cons_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Cons_Rap.*;
import java.lang.reflect.Constructor;
import java.util.HashMap;

public class Cons_Rflect<Typ>
{
//	public static final Clas_Rap Class=Init_StRt(Cons_Reflect.class
//		,Clas_Rap.class
//	);/*Dep ?done*/

	public Constructor<Typ> Cons;
	public Object[] Par_List;
	public int[] IndX_List;
		public Typ Cal(Object... PRg)
		{return Try_Inv(Cons,PRg);}
			public void P(Object... PRg)
			{Cal(PRg);}

	public static final HashMap<Constructor<?>,Cons_Rflect<?>> Reg=new HashMap<>();
		public static <Typ> Cons_Rflect<Typ> Get(Constructor<Typ> Constructr)
		{
			if(Reg.containsKey(Constructr))
			{
				return (Cons_Rflect<Typ>)Reg.get(Constructr);
			}
			else
			{
				Cons_Rflect<Typ> Ret=new Cons_Rflect(Constructr);
				Reg.put(Constructr,Ret);

				return Ret;
			}
		}
		public static <Typ> Cons_Rflect<Typ> Reg(Constructor<Typ> Constructr,Cons_Rflect<Typ> Rflect)
		{
			if(Reg.containsKey(Constructr))
			{
				return (Cons_Rflect<Typ>)Reg.get(Constructr);
			}
			else
			{
				Cons_Rflect<Typ> Rsult=new Cons_Rflect(Constructr);
				Reg.put(Constructr,Rsult);

				return Rsult;
			}
		}

	public Cons_Rflect(Constructor<Typ> Cons)
	{
		this.Cons=Cons;
		Reg(Cons,this);
	}
		public Cons_Rflect(Cons_Rflect<Typ> Cop)
		{this(Cop.Cons);}
	public Cons_Rflect(Class<Typ> Clas,Class<?>... PRg)
	{this(Cons_Rap.Try_Get_Cons(Clas,PRg));}
	public Cons_Rflect()
	{}

//	static{Init_Nd(Cons_Reflect.class);}
}