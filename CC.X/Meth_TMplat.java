package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Encycloped.Concept.Solut.Purpose;
import CC.Util.Reg.Reg_Abs.Registry;

public class Meth_TMplat extends Purpose.Prp_Get_Abs.Prp_Get
{
	public static final Clas_Rap Class=Init_StRt(Meth_TMplat.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Meth_TMplat(String Nam){}
	public Meth_TMplat(){}

	public Object P;

	public static final Registry<Meth_TMplat> Registry=new Registry<>("Meth_Tmplat"
		,new Meth_TMplat("Access items by index.")
		,new Meth_TMplat("Access items by non linear input.")
	);

	static{Init_Nd(Meth_TMplat.class);}
}