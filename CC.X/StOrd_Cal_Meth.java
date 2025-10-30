package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.FEld_Rap.Try_Get_Declard_FEld;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.FEld_StAt;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Fun.Act_Get;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X.Fun.Run.If_Act;
import CC.Bool.Point_ID;
import CC.$.Q$.Point$;
import CC.$.$Q.$Point;
import CC.Util.Prim.Point_Havr;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Meth_Rap.Try_Get_Meth;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Meth_Rap.Try_Inv_Inst;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class StOrd_Cal_Meth<Rsult> implements Runnable,$Point<Rsult>
{
//	public static final Clas_Rap Class=Init_StRt(Stord_Cal_Meth.class
//		,Clas_Rap.class
//	);/*Dep ?done*/

	public Method Meth;
	public Object Inst;
	public Object[] PRg;
	public Point$<Rsult> Rsult;
	@Override
	public void run()
	{Rsult.Point$(Try_Inv_Inst(Meth,Inst,PRg));}
	@Override
	public Rsult $Point()
	{return Try_Inv_Inst(Meth,Inst,PRg);}

	/*Shouldn't be here.*/
	public static <Typ>Act_Get<Typ> Get_Chek(Point_Havr<Typ> Get,$Point<Typ> From){return new Act_Get<>(new If_Act(Get,Point_ID.No_Nul(),From),Get);}
	public static <Typ>Act_Get<Typ> Init(Field Feld_,$Point<Typ> From){return Get_Chek(FEld_StAt.Get(Feld_),From);}
		public static Act_Get<Method> Meth_Init(Field Feld_,Class Clas,String NAm,Class... PRg){return Init(Feld_,new StOrd_Cal_Meth<>(Try_Get_Meth,Clas,NAm,PRg));}
			public static Act_Get<Method> Meth_Init(Class Clas,String FEld_,String NAm,Class... PRg){return Meth_Init(Try_Get_Declard_FEld(Clas,FEld_),Clas,NAm,PRg);}
				public static Act_Get<Method> Meth_Init(Class Clas,String NAm,Class... Par_List){return Meth_Init(Clas,NAm,NAm,Par_List);}
	public static void P()
	{}

	public StOrd_Cal_Meth(Method Meth,Object Inst,Object... PRg)
	{
		this.Meth=Meth;
		this.Inst=Inst;
		this.PRg=PRg;
	}
	public StOrd_Cal_Meth()
	{}

//	static{Init_Nd(Stord_Cal_Meth.class);}
}