import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class WM100_CourseDeliveryMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseDeliveryMstRenewAndCreate(int x,int y,String WhCd,String CourseGpCd,String CourseCd,String DeliCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==WhCd||"".equals(WhCd)	) {WhCd 		= A00000_Main.ClWh;}
		if(null==CourseGpCd				) {CourseGpCd	= "";}
		if(null==CourseCd				) {CourseCd		= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,550,780,"Corgi00コース届先マスタ登録・更新　WM100_CourseDeliveryMst_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		Object[][] RtCourseDeliveryMSTRt =	M100_CourseDeliveryMSTRt.RtCourseDeliveryMSTRt();
		
		JLabel LB_WhCd					= B100_FrameParts.JLabelSet(	  0, 25,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColWhCd][3]						+":",	11,1);
		JLabel LB_CourseGpCd			= B100_FrameParts.JLabelSet(	  0, 50,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpCd][3]				+":",	11,1);
		JLabel LB_CourseGpName			= B100_FrameParts.JLabelSet(	  0, 75,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpName][3]				+":",	11,1);
		JLabel LB_CourseCd				= B100_FrameParts.JLabelSet(	  0,100,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseCd][3]					+":",	11,1);
		JLabel LB_CourseName			= B100_FrameParts.JLabelSet(	  0,125,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseName][3]				+":",	11,1);
		JLabel LB_DeliCd				= B100_FrameParts.JLabelSet(	  0,150,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliCd][3]					+":",	11,1);
		JLabel LB_DeliName				= B100_FrameParts.JLabelSet(	  0,175,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliName][3]					+":",	11,1);
		JLabel LB_DriverWhCd			= B100_FrameParts.JLabelSet(	  0,200,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverWhCd][3]				+":",	11,1);
		JLabel LB_DriverCompanyCd		= B100_FrameParts.JLabelSet(	  0,225,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCompanyCd][3]			+":",	11,1);
		JLabel LB_DriverCompanyName		= B100_FrameParts.JLabelSet(	  0,250,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCompanyCd][3]			+":",	11,1);
		JLabel LB_DriverCd				= B100_FrameParts.JLabelSet(	  0,275,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCd][3]					+":",	11,1);
		JLabel LB_DriverName			= B100_FrameParts.JLabelSet(	  0,300,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverName][3]				+":",	11,1);
		JLabel LB_SetBinNo				= B100_FrameParts.JLabelSet(	  0,325,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColSetBinNo][3]					+":",	11,1);
		JLabel LB_OnePitOneDeliveryFg	= B100_FrameParts.JLabelSet(	  0,350,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColOnePitOneDeliveryFg][3]		+":",	11,1);
		JLabel LB_EntryDate				= B100_FrameParts.JLabelSet(	  0,375,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryDate][3]				+":",	11,1);
		JLabel LB_UpdateDate			= B100_FrameParts.JLabelSet(	  0,400,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateDate][3]				+":",	11,1);
		JLabel LB_EntryUser				= B100_FrameParts.JLabelSet(	  0,425,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryUser][3]				+":",	11,1);
		JLabel LB_UpdateUser			= B100_FrameParts.JLabelSet(	  0,450,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateUser][3]				+":",	11,1);
		JLabel LB_CourseOrder			= B100_FrameParts.JLabelSet(	  0,475,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseOrder][3]				+":",	11,1);

		final JComboBox  TB_WhCd					= B100_FrameParts.JComboBoxSet( 	150, 25,200,20,B100_DefaultVariable.WhList[0],11);
		final JTextField TB_CourseGpCd				= B100_FrameParts.JTextFieldSet(	150, 50,100,20,"",11,0);
		final JTextField TB_CourseGpName			= B100_FrameParts.JTextFieldSet(	150, 75,100,20,"",11,0);
		final JTextField TB_CourseCd				= B100_FrameParts.JTextFieldSet(	150,100,100,20,"",11,0);
		final JTextField TB_CourseName				= B100_FrameParts.JTextFieldSet(	150,125,200,20,"",11,0);
		final JTextField TB_DeliCd					= B100_FrameParts.JTextFieldSet(	150,150,100,20,"",11,0);
		final JTextField TB_DeliName				= B100_FrameParts.JTextFieldSet(	150,175,200,20,"",11,0);
		final JComboBox  TB_DriverWhCd				= B100_FrameParts.JComboBoxSet( 	150,200,200,20,B100_DefaultVariable.WhList[0],11);
		final JTextField TB_DriverCompanyCd			= B100_FrameParts.JTextFieldSet(	150,225,100,20,"",11,0);
		final JTextField TB_DriverCompanyName		= B100_FrameParts.JTextFieldSet(	150,250,200,20,"",11,0);
		final JTextField TB_DriverCd				= B100_FrameParts.JTextFieldSet(	150,275,100,20,"",11,0);
		final JTextField TB_DriverName				= B100_FrameParts.JTextFieldSet(	150,300,200,20,"",11,0);
		final JTextField TB_SetBinNo				= B100_FrameParts.JTextFieldSet(	150,325,100,20,"",11,1);
		final JTextField TB_OnePitOneDeliveryFg		= B100_FrameParts.JTextFieldSet(	150,350,100,20,"",11,1);
		final JTextField TB_EntryDate				= B100_FrameParts.JTextFieldSet(	150,375,100,20,"",11,0);
		final JTextField TB_UpdateDate				= B100_FrameParts.JTextFieldSet(	150,400,150,20,"",11,0);
		final JTextField TB_EntryUser				= B100_FrameParts.JTextFieldSet(	150,425,150,20,"",11,0);
		final JTextField TB_UpdateUser				= B100_FrameParts.JTextFieldSet(	150,450,150,20,"",11,0);
		final JTextField TB_CourseOrder				= B100_FrameParts.JTextFieldSet(	150,475,150,20,"",11,0);
		
		TB_WhCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],WhCd,true));
		TB_DriverWhCd.setSelectedIndex(	B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],WhCd,true));
		
		main_fm.add(LB_WhCd);
		main_fm.add(LB_CourseGpCd);
		main_fm.add(LB_CourseGpName);
		main_fm.add(LB_CourseCd);
		main_fm.add(LB_CourseName);
		main_fm.add(LB_DeliCd);
		main_fm.add(LB_DeliName);
		main_fm.add(LB_DriverWhCd);
		main_fm.add(LB_DriverCompanyCd);
		main_fm.add(LB_DriverCompanyName);
		main_fm.add(LB_DriverCd);
		main_fm.add(LB_DriverName);
		main_fm.add(LB_SetBinNo);
		main_fm.add(LB_OnePitOneDeliveryFg);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		main_fm.add(LB_CourseOrder);

		main_fm.add(TB_WhCd);
		main_fm.add(TB_CourseGpCd);
		main_fm.add(TB_CourseGpName);
		main_fm.add(TB_CourseCd);
		main_fm.add(TB_CourseName);
		main_fm.add(TB_DeliCd);
		main_fm.add(TB_DeliName);
		main_fm.add(TB_DriverWhCd);
		main_fm.add(TB_DriverCompanyCd);
		main_fm.add(TB_DriverCompanyName);
		main_fm.add(TB_DriverCd);
		main_fm.add(TB_DriverName);
		main_fm.add(TB_SetBinNo);
		main_fm.add(TB_OnePitOneDeliveryFg);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		main_fm.add(TB_CourseOrder);
		
		
		
		
		main_fm.setVisible(true);
		RenewFg=true;
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
			}
		});
	}
	
	
	private static Object[][] CourseDeliveryMSTRt(
			String WhCd,String CourseGpCd,String CourseCd,String DeliCd){
		ArrayList<String> SearchWhCd				= new ArrayList<String>();
		ArrayList<String> SearchWHName				= new ArrayList<String>();
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();
		ArrayList<String> SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String> SearchCourseCd			= new ArrayList<String>();
		ArrayList<String> SearchCourseName			= new ArrayList<String>();
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();
		ArrayList<String> SearchDeliName			= new ArrayList<String>();
		ArrayList<Integer> SearchCourseOrderMin		= new ArrayList<Integer>();
		ArrayList<Integer> SearchCourseOrderMax		= new ArrayList<Integer>();
		ArrayList<String> SearchDriverWhCd			= new ArrayList<String>();
		ArrayList<String> SearchDriverWhName		= new ArrayList<String>();
		ArrayList<String> SearchDriverCompanyCd		= new ArrayList<String>();
		ArrayList<String> SearchDriverCompanyName	= new ArrayList<String>();
		ArrayList<String> SearchDriverCd			= new ArrayList<String>();
		ArrayList<String> SearchDriverName			= new ArrayList<String>();
		ArrayList<Integer> SearchSetBinNo			= new ArrayList<Integer>();
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();
		boolean AllSearch	 = false;
		
		WhCd		= B100_TextControl.Trim(WhCd);
		CourseGpCd	= B100_TextControl.Trim(CourseGpCd);
		CourseCd	= B100_TextControl.Trim(CourseCd);
		DeliCd		= B100_TextControl.Trim(DeliCd);
		
		if(!"".equals(WhCd)			){SearchWhCd.add(WhCd);}
		if(!"".equals(CourseGpCd)	){SearchCourseGpCd.add(CourseGpCd);}
		if(!"".equals(CourseCd)		){SearchCourseCd.add(CourseCd);}
		if(!"".equals(DeliCd)		){SearchDeliCd.add(DeliCd);}
		
		Object[][] CourseDeliveryMSTRt	= M100_CourseDeliveryMSTRt.CourseDeliveryMSTRt(
									SearchWhCd
									,SearchWHName
									,SearchCourseGpCd
									,SearchCourseGpName
									,SearchCourseCd
									,SearchCourseName
									,SearchDeliCd
									,SearchDeliName
									,SearchCourseOrderMin
									,SearchCourseOrderMax
									,SearchDriverWhCd
									,SearchDriverWhName
									,SearchDriverCompanyCd
									,SearchDriverCompanyName
									,SearchDriverCd
									,SearchDriverName
									,SearchSetBinNo
									,SearchEntryDateStr
									,SearchEntryDateEnd
									,SearchUpdateDateStr
									,SearchUpdateDateEnd
									,AllSearch
									);
		
		return CourseDeliveryMSTRt;
	}
}