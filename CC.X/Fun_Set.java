package CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.X;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;

import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Inst_Typ_Par;
import CC.Util.List.Map_Plus;

import java.util.HashMap;

public interface Fun_Set<Typ> extends Inst_Typ_Par<Typ>
{
	Clas_Rap Class=Init_StRt(Fun_Set.class
		,Clas_Rap.class
	);/*Dep ?done*/

	class Fun_Set_List<Set extends Fun_Set,Slf,Rap_Slf extends Set>
	{
		public static final Clas_Rap Class=Init_StRt(Fun_Set_List.class
			,Clas_Rap.class
		);/*Dep ?done*/

		public Fun_Set_List(HashMap<Class<?>,Set> List){this.List=List;}
			public Fun_Set_List(Object[] List){this(Map_Plus.Put_List_New(List));}
			public Fun_Set_List(){this(new HashMap<>());}
		public Fun_Set_List(HashMap<Class<?>,Set> List,Class<Slf> Slf,Rap_Slf Rap_Slf)
		{
			this(List);
			this.Its_Own=Slf;
			this.Rap_Slf=Rap_Slf;
			List.put(Slf,Rap_Slf);
		}
			public Fun_Set_List(Object[] List,Class<Slf> Slf,Rap_Slf Rap_Slf){this(Map_Plus.Put_List_New(List),Slf,Rap_Slf);}

		public HashMap<Class<?>,Set> List;
			public Class<Slf> Its_Own;
			public Rap_Slf Rap_Slf;
		public boolean Cont(Class<?> Clas){return List.containsKey(Clas);}
		public <Typ>Set Get(Class<Typ> Clas){return (Clas.isAssignableFrom(Its_Own))?Rap_Slf:List.get(Clas);}
			public Set Get(Object Inst){return Get(Inst.getClass());}

		static{Init_Nd(Fun_Set_List.class);}
	}
}