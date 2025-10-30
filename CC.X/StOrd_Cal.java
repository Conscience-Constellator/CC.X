package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Meth_Rap.Try_Inv_Inst;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Prim.Point_Havr;

public class StOrd_Cal<Ret>
{
	public static final Clas_Rap Class=Init_StRt(StOrd_Cal.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public StOrd_Cal(Meth_Sig Meth,Object Inst,Point_Havr<Ret> Ret,Object... Par_List)
	{
		this.Meth=Meth;
		this.Inst=Inst;
		this.Ret=Ret;
		this.Par_List=Par_List;
	}
	public StOrd_Cal(){}

	public Meth_Sig Meth;
	public Object Inst;
	public Object[] Par_List;
	public Point_Havr<Ret> Ret;

	public void Cal(){Ret.Point$(Try_Inv_Inst(Meth.Get(),Inst,Par_List));}

	static{Init_Nd(StOrd_Cal.class);}
}