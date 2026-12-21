import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WM100_ClMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	public static void ClMstRenewAndCreate(int x,int y,String TgtClCd) {
		if(null==TgtClCd) {TgtClCd="";}
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,700,"Corgi00荷主登録・修正　WM100_ClMst_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00荷主登録・修正.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtClMstRt	= M100_ClMstRt.RtClMstRt();
		
		JLabel LB_cl_cd			= B100_FrameParts.JLabelSet(  0, 40,100,20,(String)RtClMstRt[M100_ClMstRt.Colcl_cd][3]		+":",	11,1);
		JLabel LB_ClGpCD		= B100_FrameParts.JLabelSet(  0, 65,100,20,(String)RtClMstRt[M100_ClMstRt.ColClGpCD][3]		+":",	11,1);
		JLabel LB_WHCD			= B100_FrameParts.JLabelSet(  0, 90,100,20,(String)RtClMstRt[M100_ClMstRt.ColWHCD][3]			+":",	11,1);
		JLabel LB_CLName01		= B100_FrameParts.JLabelSet(  0,115,100,20,(String)RtClMstRt[M100_ClMstRt.ColCLName01][3]	+":",	11,1);
		JLabel LB_CLName02		= B100_FrameParts.JLabelSet(  0,140,100,20,(String)RtClMstRt[M100_ClMstRt.ColCLName02][3]	+":",	11,1);
		JLabel LB_CLName03		= B100_FrameParts.JLabelSet(  0,165,100,20,(String)RtClMstRt[M100_ClMstRt.ColCLName03][3]	+":",	11,1);
		JLabel LB_Post			= B100_FrameParts.JLabelSet(  0,190,100,20,(String)RtClMstRt[M100_ClMstRt.ColPost][3]			+":",	11,1);
		JLabel LB_Add01			= B100_FrameParts.JLabelSet(  0,215,100,20,(String)RtClMstRt[M100_ClMstRt.ColAdd01][3]		+":",	11,1);
		JLabel LB_Add02			= B100_FrameParts.JLabelSet(  0,240,100,20,(String)RtClMstRt[M100_ClMstRt.ColAdd02][3]		+":",	11,1);
		JLabel LB_Add03			= B100_FrameParts.JLabelSet(  0,265,100,20,(String)RtClMstRt[M100_ClMstRt.ColAdd03][3]		+":",	11,1);
		JLabel LB_Tel			= B100_FrameParts.JLabelSet(  0,290,100,20,(String)RtClMstRt[M100_ClMstRt.ColTel][3]			+":",	11,1);
		JLabel LB_Fax			= B100_FrameParts.JLabelSet(  0,315,100,20,(String)RtClMstRt[M100_ClMstRt.ColFax][3]			+":",	11,1);
		JLabel LB_Mail			= B100_FrameParts.JLabelSet(  0,340,100,20,(String)RtClMstRt[M100_ClMstRt.ColMail][3]			+":",	11,1);
		JLabel LB_Com01			= B100_FrameParts.JLabelSet(  0,365,100,20,(String)RtClMstRt[M100_ClMstRt.ColCom01][3]		+":",	11,1);
		JLabel LB_Com02			= B100_FrameParts.JLabelSet(  0,390,100,20,(String)RtClMstRt[M100_ClMstRt.ColCom02][3]		+":",	11,1);
		JLabel LB_Com03			= B100_FrameParts.JLabelSet(  0,415,100,20,(String)RtClMstRt[M100_ClMstRt.ColCom03][3]		+":",	11,1);
		JLabel LB_ShimeDate		= B100_FrameParts.JLabelSet(  0,440,100,20,(String)RtClMstRt[M100_ClMstRt.ColShimeDate][3]	+":",	11,1);
		JLabel LB_ShimeBasis	= B100_FrameParts.JLabelSet(  0,465,100,20,(String)RtClMstRt[M100_ClMstRt.ColShimeBasis][3]	+":",	11,1);
		JLabel LB_EntryDate		= B100_FrameParts.JLabelSet(  0,490,100,20,(String)RtClMstRt[M100_ClMstRt.ColEntryDate][3]	+":",	11,1);
		JLabel LB_UpdateDate	= B100_FrameParts.JLabelSet(  0,515,100,20,(String)RtClMstRt[M100_ClMstRt.ColUpdateDate][3]	+":",	11,1);
		JLabel LB_EntryUser		= B100_FrameParts.JLabelSet(  0,540,100,20,(String)RtClMstRt[M100_ClMstRt.ColEntryUser][3]	+":",	11,1);
		JLabel LB_UpdateUser	= B100_FrameParts.JLabelSet(  0,565,100,20,(String)RtClMstRt[M100_ClMstRt.ColUpdateUser][3]	+":",	11,1);
		JLabel LB_PTMSCD		= B100_FrameParts.JLabelSet(  0,590,100,20,(String)RtClMstRt[M100_ClMstRt.ColPTMSCD][3]		+":",	11,1);
		
		final JTextField TB_cl_cd		 = B100_FrameParts.JTextFieldSet(100, 40,100,20,"",11,0);	//荷主CD
		final JComboBox  TB_ClGpCD	  	 = B100_FrameParts.JComboBoxSet( 100, 65,250,20,B100_DefaultVariable.ClGpList[0],	11);		//荷主グループCD
		final JComboBox  TB_WHCD	  	 = B100_FrameParts.JComboBoxSet( 100, 90,250,20,B100_DefaultVariable.WhList[0],	11);		//担当倉庫
		final JTextField  TB_CLName01	 = B100_FrameParts.JTextFieldSet(100,115,200,20,"",11,0);	//荷主表記名
		final JTextField  TB_CLName02	 = B100_FrameParts.JTextFieldSet(100,140,200,20,"",11,0);	//荷主正式名
		final JTextField  TB_CLName03	 = B100_FrameParts.JTextFieldSet(100,165,200,20,"",11,0);	//荷主略名
		final JTextField  TB_Post		 = B100_FrameParts.JTextFieldSet(100,190,100,20,"",11,0);	//郵便番号
		final JTextField  TB_Add01		 = B100_FrameParts.JTextFieldSet(100,215,250,20,"",11,0);	//住所1
		final JTextField  TB_Add02		 = B100_FrameParts.JTextFieldSet(100,240,250,20,"",11,0);	//住所2
		final JTextField  TB_Add03		 = B100_FrameParts.JTextFieldSet(100,265,250,20,"",11,0);	//住所3
		final JTextField  TB_Tel		 = B100_FrameParts.JTextFieldSet(100,290,100,20,"",11,0);	//電話番号
		final JTextField  TB_Fax		 = B100_FrameParts.JTextFieldSet(100,315,100,20,"",11,0);	//FAX
		final JTextField  TB_Mail		 = B100_FrameParts.JTextFieldSet(100,340,250,20,"",11,0);	//メールアドレス
		final JTextField  TB_Com01		 = B100_FrameParts.JTextFieldSet(100,365,250,20,"",11,0);	//コメント1
		final JTextField  TB_Com02		 = B100_FrameParts.JTextFieldSet(100,390,250,20,"",11,0);	//コメント2
		final JTextField  TB_Com03		 = B100_FrameParts.JTextFieldSet(100,415,250,20,"",11,0);	//コメント3
		final JComboBox  TB_ShimeDate	 = B100_FrameParts.JComboBoxSet( 100,440, 50,20,B100_DefaultVariable.ShimeDateList[0],11);	//運賃締日
		final JComboBox  TB_ShimeBasis	 = B100_FrameParts.JComboBoxSet( 100,465,150,20,B100_DefaultVariable.DeliFeeNorm[0],	11);	//請求基準
		final JTextField  TB_EntryDate	 = B100_FrameParts.JTextFieldSet(100,490,250,20,"",11,0);	//データ登録日時
		final JTextField  TB_UpdateDate	 = B100_FrameParts.JTextFieldSet(100,515,250,20,"",11,0);	//データ更新日時
		final JTextField  TB_EntryUser	 = B100_FrameParts.JTextFieldSet(100,540,250,20,"",11,0);	//登録者コード
		final JTextField  TB_UpdateUser	 = B100_FrameParts.JTextFieldSet(100,565,250,20,"",11,0);	//更新者コード
		final JTextField  TB_PTMSCD		 = B100_FrameParts.JTextFieldSet(100,590,100,20,"",11,0);	//基幹SYS荷主コード
		
		TB_cl_cd.setEnabled(false);
		TB_EntryDate.setEditable(false);	//データ登録日時
		TB_UpdateDate.setEditable(false);	//データ更新日時
		TB_EntryUser.setEditable(false);	//登録者コード
		TB_UpdateUser.setEditable(false);	//更新者コード
		
		for(int i=0;i<B100_DefaultVariable.ClGpList[1].length;i++) {
			if((""+A00000_Main.ClGp).equals(""+B100_DefaultVariable.ClGpList[1][i])) {
				TB_ClGpCD.setSelectedIndex(i);
			}
		}
		
		for(int i=0;i<B100_DefaultVariable.WhList[1].length;i++) {
			if((""+A00000_Main.ClWh).equals(""+B100_DefaultVariable.WhList[1][i])) {
				TB_WHCD.setSelectedIndex(i);
			}
		}
		
		TB_ShimeDate.setSelectedIndex(28);
		TB_ShimeBasis.setSelectedIndex(0);
		
		if(!"".equals(TgtClCd)) {
			ArrayList<String> SearchClGpCD = new ArrayList<String>();
			ArrayList<String> SearchCLCD = new ArrayList<String>();
			ArrayList<String> SearchCLName = new ArrayList<String>();
			ArrayList<String> SearchPost = new ArrayList<String>();
			ArrayList<String> searchAdd = new ArrayList<String>();
			ArrayList<String> SearchTel = new ArrayList<String>();
			ArrayList<String> SearchFax = new ArrayList<String>();
			ArrayList<String> SearchMail = new ArrayList<String>();
			ArrayList<String> SearchCom = new ArrayList<String>();
			ArrayList<String> SearchWHCD = new ArrayList<String>();
			boolean AllSearch = false;
			
			SearchCLCD.add(TgtClCd);
			
			Object[][] ClMstRt = M100_ClMstRt.ClMstRt(
						SearchClGpCD,SearchCLCD,SearchCLName,SearchPost,searchAdd,
						SearchTel,SearchFax,SearchMail,SearchCom,SearchWHCD,AllSearch);
			
			if(0<ClMstRt.length) {
				TB_cl_cd.setText(		""+ClMstRt[0][M100_ClMstRt.Colcl_cd]);
				TB_CLName01.setText(	""+ClMstRt[0][M100_ClMstRt.ColCLName01]);
				TB_CLName02.setText(	""+ClMstRt[0][M100_ClMstRt.ColCLName02]);
				TB_CLName03.setText(	""+ClMstRt[0][M100_ClMstRt.ColCLName03]);
				TB_Post.setText(		""+ClMstRt[0][M100_ClMstRt.ColPost]);
				TB_Add01.setText(		""+ClMstRt[0][M100_ClMstRt.ColAdd01]);
				TB_Add02.setText(		""+ClMstRt[0][M100_ClMstRt.ColAdd02]);
				TB_Add03.setText(		""+ClMstRt[0][M100_ClMstRt.ColAdd03]);
				TB_Tel.setText(			""+ClMstRt[0][M100_ClMstRt.ColTel]);
				TB_Fax.setText(			""+ClMstRt[0][M100_ClMstRt.ColFax]);
				TB_Mail.setText(		""+ClMstRt[0][M100_ClMstRt.ColMail]);
				TB_Com01.setText(		""+ClMstRt[0][M100_ClMstRt.ColCom01]);
				TB_Com02.setText(		""+ClMstRt[0][M100_ClMstRt.ColCom02]);
				TB_Com03.setText(		""+ClMstRt[0][M100_ClMstRt.ColCom03]);
				TB_EntryDate.setText(	""+ClMstRt[0][M100_ClMstRt.ColEntryDate]);
				TB_UpdateDate.setText(	""+ClMstRt[0][M100_ClMstRt.ColUpdateDate]);
				TB_EntryUser.setText(	""+ClMstRt[0][M100_ClMstRt.ColEntryUser]);
				TB_UpdateUser.setText(	""+ClMstRt[0][M100_ClMstRt.ColUpdateUser]);
				TB_PTMSCD.setText(		""+ClMstRt[0][M100_ClMstRt.ColPTMSCD]);
				
				for(int i=0;i<B100_DefaultVariable.ClGpList[1].length;i++) {
					if((""+ClMstRt[0][M100_ClMstRt.ColClGpCD]).equals(""+B100_DefaultVariable.ClGpList[1][i])) {
						TB_ClGpCD.setSelectedIndex(i);
					}
				}
				
				for(int i=0;i<B100_DefaultVariable.WhList[1].length;i++) {
					if((""+ClMstRt[0][M100_ClMstRt.ColWHCD]).equals(""+B100_DefaultVariable.WhList[1][i])) {
						TB_WHCD.setSelectedIndex(i);
					}
				}
				
				for(int i=0;i<B100_DefaultVariable.ShimeDateList.length;i++) {
					if((""+ClMstRt[0][M100_ClMstRt.ColShimeDate]).equals(""+B100_DefaultVariable.ShimeDateList[i])) {
						TB_ShimeDate.setSelectedIndex(i);
					}
				}
				
				for(int i=0;i<B100_DefaultVariable.DeliFeeNorm[1].length;i++) {
					if((""+ClMstRt[0][M100_ClMstRt.ColShimeBasis]).equals(""+B100_DefaultVariable.DeliFeeNorm[1][i])) {
						TB_ShimeBasis.setSelectedIndex(i);
					}
				}
			}
		}
		
		main_fm.add(LB_cl_cd);
		main_fm.add(LB_ClGpCD);
		main_fm.add(LB_WHCD);
		main_fm.add(LB_CLName01);
		main_fm.add(LB_CLName02);
		main_fm.add(LB_CLName03);
		main_fm.add(LB_Post);
		main_fm.add(LB_Add01);
		main_fm.add(LB_Add02);
		main_fm.add(LB_Add03);
		main_fm.add(LB_Tel);
		main_fm.add(LB_Fax);
		main_fm.add(LB_Mail);
		main_fm.add(LB_Com01);
		main_fm.add(LB_Com02);
		main_fm.add(LB_Com03);
		main_fm.add(LB_ShimeDate);
		main_fm.add(LB_ShimeBasis);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		main_fm.add(LB_PTMSCD);
		
		main_fm.add(TB_cl_cd);
		main_fm.add(TB_ClGpCD);
		main_fm.add(TB_WHCD);
		main_fm.add(TB_CLName01);
		main_fm.add(TB_CLName02);
		main_fm.add(TB_CLName03);
		main_fm.add(TB_Post);
		main_fm.add(TB_Add01);
		main_fm.add(TB_Add02);
		main_fm.add(TB_Add03);
		main_fm.add(TB_Tel);
		main_fm.add(TB_Fax);
		main_fm.add(TB_Mail);
		main_fm.add(TB_Com01);
		main_fm.add(TB_Com02);
		main_fm.add(TB_Com03);
		main_fm.add(TB_ShimeDate);
		main_fm.add(TB_ShimeBasis);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		main_fm.add(TB_PTMSCD);
		
		main_fm.setVisible(true);
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String Getcl_cd 		= TB_cl_cd.getText();		//荷主CD
				String GetClGpCD 		= ""+B100_DefaultVariable.ClGpList[1][TB_ClGpCD.getSelectedIndex()];	//荷主グループCD
				String GetWHCD 			= ""+B100_DefaultVariable.WhList[1][TB_WHCD.getSelectedIndex()];		//担当倉庫
				String GetCLName01 		= TB_CLName01.getText();	//荷主表記名
				String GetCLName02 		= TB_CLName02.getText();	//荷主正式名
				String GetCLName03 		= TB_CLName03.getText();	//荷主略名
				String GetPost 			= TB_Post.getText();		//郵便番号
				String GetAdd01 		= TB_Add01.getText();		//住所1
				String GetAdd02 		= TB_Add02.getText();		//住所2
				String GetAdd03 		= TB_Add03.getText();		//住所3
				String GetTel 			= TB_Tel.getText();			//電話番号
				String GetFax			= TB_Fax.getText();			//FAX
				String GetMail 			= TB_Mail.getText();		//メールアドレス
				String GetCom01 		= TB_Com01.getText();		//コメント1
				String GetCom02 		= TB_Com02.getText();		//コメント2
				String GetCom03 		= TB_Com03.getText();		//コメント3
				String GetShimeDate 	= ""+B100_DefaultVariable.ShimeDateList[1][TB_ShimeDate.getSelectedIndex()];	//運賃締日
				String GetShimeBasis 	= ""+B100_DefaultVariable.DeliFeeNorm[1][TB_ShimeBasis.getSelectedIndex()];	//請求基準
				String GetPTMSCD 		= TB_PTMSCD.getText();		//基幹SYS荷主コード
				
				if(null==Getcl_cd		){Getcl_cd 		= "";}
				if(null==GetClGpCD		){GetClGpCD 	= "";}
				if(null==GetWHCD		){GetWHCD 		= "";}
				if(null==GetCLName01	){GetCLName01 	= "";}
				if(null==GetCLName02	){GetCLName02 	= "";}
				if(null==GetCLName03	){GetCLName03 	= "";}
				if(null==GetPost		){GetPost 		= "";}
				if(null==GetAdd01		){GetAdd01 		= "";}
				if(null==GetAdd02		){GetAdd02 		= "";}
				if(null==GetAdd03		){GetAdd03 		= "";}
				if(null==GetTel			){GetTel 		= "";}
				if(null==GetFax			){GetFax 		= "";}
				if(null==GetMail		){GetMail 		= "";}
				if(null==GetCom01		){GetCom01 		= "";}
				if(null==GetCom02		){GetCom02 		= "";}
				if(null==GetCom03		){GetCom03 		= "";}
				if(null==GetShimeDate	){GetShimeDate 	= "";}
				if(null==GetShimeBasis	){GetShimeBasis	= "";}
				if(null==GetPTMSCD		){GetPTMSCD 	= "";}
				
				Getcl_cd		= B100_TextControl.Trim(Getcl_cd);
				GetClGpCD		= B100_TextControl.Trim(GetClGpCD);
				GetWHCD			= B100_TextControl.Trim(GetWHCD);
				GetCLName01		= B100_TextControl.Trim(GetCLName01);
				GetCLName02		= B100_TextControl.Trim(GetCLName02);
				GetCLName03		= B100_TextControl.Trim(GetCLName03);
				GetPost			= B100_TextControl.Trim(GetPost);
				GetAdd01		= B100_TextControl.Trim(GetAdd01);
				GetAdd02		= B100_TextControl.Trim(GetAdd02);
				GetAdd03		= B100_TextControl.Trim(GetAdd03);
				GetTel			= B100_TextControl.Trim(GetTel);
				GetFax			= B100_TextControl.Trim(GetFax);
				GetMail			= B100_TextControl.Trim(GetMail);
				GetCom01		= B100_TextControl.Trim(GetCom01);
				GetCom02		= B100_TextControl.Trim(GetCom02);
				GetCom03		= B100_TextControl.Trim(GetCom03);
				GetShimeDate	= B100_TextControl.Trim(GetShimeDate);
				GetShimeBasis	= B100_TextControl.Trim(GetShimeBasis);
				GetPTMSCD		= B100_TextControl.Trim(GetPTMSCD);
				
				GetPost			= B100_TextControl.num_only_String(GetPost);
				GetTel			= B100_TextControl.num_only_String(GetTel);
				GetFax			= B100_TextControl.num_only_String(GetFax);
				GetShimeDate	= B100_TextControl.num_only_String(GetShimeDate);	if("".equals(GetShimeDate)) {GetShimeDate   = "99";}
				GetShimeBasis	= B100_TextControl.num_only_String(GetShimeBasis);	if("".equals(GetShimeBasis)) {GetShimeBasis = "0";}
				
				if(!"".equals(GetCLName01)) {
					if("".equals(Getcl_cd)) {
						Getcl_cd = M100_ClMstRt.NewClCdGet(1)[0];
					}
					
					String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
					
					String[][] SetString = {
							{"cl_cd",		"1","1",Getcl_cd}		//荷主CD
							,{"ClGpCD",		"1","1",GetClGpCD}		//荷主グループCD
							,{"WHCD",		"1","1",GetWHCD}		//担当倉庫
							,{"CLName01",	"1","1",GetCLName01}	//荷主表記名
							,{"CLName02",	"1","1",GetCLName02}	//荷主正式名
							,{"CLName03",	"1","1",GetCLName03}	//荷主略名
							,{"Post",		"1","1",GetPost}		//郵便番号
							,{"Add01",		"1","1",GetAdd01}		//住所1
							,{"Add02",		"1","1",GetAdd02}		//住所2
							,{"Add03",		"1","1",GetAdd03}		//住所3
							,{"Tel",		"1","1",GetTel}			//電話番号
							,{"Fax",		"1","1",GetFax}			//FAX
							,{"Mail",		"1","1",GetMail}		//メールアドレス
							,{"Com01",		"1","1",GetCom01}		//コメント1
							,{"Com02",		"1","1",GetCom02}		//コメント2
							,{"Com03",		"1","1",GetCom03}		//コメント3
							,{"ShimeDate",	"1","1",GetShimeDate}	//運賃締日
							,{"ShimeBasis",	"1","1",GetShimeBasis}	//請求基準
							,{"EntryDate",	"1","0",now_dtm}		//データ登録日時
							,{"UpdateDate",	"1","1",now_dtm}		//データ更新日時
							,{"EntryUser",	"1","0","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者コード
							,{"UpdateUser",	"1","1","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者コード
							,{"PTMSCD",		"1","1",GetPTMSCD}		//基幹システム荷主コード
					};
					
					String tgt_table = "KM0030_CLIENTMST";
					String[][] field_name = new String[SetString.length][3];
					String[][] entry_data = new String[1][SetString.length];
					String[] judg_field = new String[1];
					String[][] judg_data = new String[1][1];
					String TgtDB = "NYANKO";
					int non_msg_fg = 1;

					judg_field[0] = "cl_cd";		//荷主CD
					judg_data[0][0] = Getcl_cd;
					
					for(int i=0;i<SetString.length;i++) {
						field_name[i][0] = SetString[i][0];
						field_name[i][1] = SetString[i][1];
						field_name[i][2] = SetString[i][2];
						entry_data[0][i] = SetString[i][3];
					}
					
					A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
					
					//荷主一覧更新
					B100_DefaultVariable.ClList();
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					ClMstRenewAndCreate(0,0,Getcl_cd);
				}else {
					JOptionPane.showMessageDialog(null, "荷主名は必要ですよ");
				}
			}
		});
		
		//郵便番号フォーカス消失時の挙動
		TB_Post.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				String GetPost = TB_Post.getText();	if(null==GetPost) {GetPost="";}
				GetPost = B100_TextControl.Trim(B100_TextControl.num_only_String(GetPost));
				TB_Post.setText(GetPost);
				
				ArrayList<String> SearchPOST = new ArrayList<String>();
				ArrayList<String> SearchAdd = new ArrayList<String>();
				boolean AllSearch = false;
				boolean PostPerfectMatch = true;
				
				if(!"".equals(GetPost)) {
					SearchPOST.add(GetPost);
				}
				
				Object[][] PostRt = M100_PostMstRt.PostRt(
							SearchPOST,
							SearchAdd,
							AllSearch,
							PostPerfectMatch);
				
				if(0<PostRt.length) {
					boolean KickFg = false;
					String GetAdd01 = TB_Add01.getText();	if(null==GetAdd01) {GetAdd01="";}
					String GetAdd02 = TB_Add02.getText();	if(null==GetAdd02) {GetAdd02="";}
					
					if("".equals(GetAdd01)&&"".equals(GetAdd02)) {
						KickFg = true;
					}
					
					if(!KickFg) {
						int option = JOptionPane.showConfirmDialog(null, "郵便番号を元に住所上書きしますか？","登録確認", JOptionPane.YES_NO_OPTION,
							      JOptionPane.WARNING_MESSAGE);
						if (option == JOptionPane.YES_OPTION){
							KickFg = true;
						}else {
							KickFg = false;
						}
					}
					
					if(KickFg) {
						TB_Add01.setText("");
						TB_Add02.setText("");
						TB_Add03.setText("");
						
						TB_Add01.setText(""+PostRt[0][M100_PostMstRt.ColPREFECTURES]+PostRt[0][M100_PostMstRt.ColMUNICI01]);
						TB_Add02.setText(""+PostRt[0][M100_PostMstRt.ColMUNICI02]);
					}
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_ClMst_00_Search.ClMstSearch(0, 0);
			}
		});
	}
}