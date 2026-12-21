import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WM100_MyDriverMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void MyDriverMstRenewAndCreate(int x,int y,String MyDriverListCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==MyDriverListCd) {MyDriverListCd	= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,500,"Corgi00俺の乗務員マスタ登録・修正　WM100_MyDriverMst_01_RenewAndCreate","");
		JLabel userinfo 	= B100_FrameParts.UserInfo();
		JButton exit_btn 	= B100_FrameParts.ExitBtn();
		JButton entry_btn 	= B100_FrameParts.EntryBtn();

		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00俺の乗務員マスタ登録・修正.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtMyDriverMstRt			= M100_MyDriverMstRt.RtMyDriverMstRt();
		
		JLabel LB_MyDriverListCd			= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColMyDriverListCd][3]				+":"	,11,1);
		JLabel LB_MyDriverListName			= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColMyDriverListName][3]			+":"	,11,1);
		JLabel LB_UseWHCD					= B100_FrameParts.JLabelSet(  0,100,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUseWHCD][3]						+":"	,11,1);
		JLabel LB_ShippingCompanyCd			= B100_FrameParts.JLabelSet(  0,125,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUseShippingCompanyCd][3]		+":"	,11,1);
		JLabel LB_UseShippingCompanyName	= B100_FrameParts.JLabelSet(  0,150,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUseShippingCompanyName][3]	+":"	,11,1);
		JLabel LB_UseUserCd					= B100_FrameParts.JLabelSet(  0,175,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUseUserCd][3]					+":"	,11,1);
		JLabel LB_UseUserName				= B100_FrameParts.JLabelSet(  0,200,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUseUserName][3]					+":"	,11,1);
		JLabel LB_EntryDate					= B100_FrameParts.JLabelSet(  0,225,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColEntryDate][3]					+":"	,11,1);
		JLabel LB_UpdateDate				= B100_FrameParts.JLabelSet(  0,250,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUpdateDate][3]					+":"	,11,1);
		JLabel LB_EntryUser					= B100_FrameParts.JLabelSet(  0,275,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColEntryUser][3]					+":"	,11,1);
		JLabel LB_UpdateUser				= B100_FrameParts.JLabelSet(  0,300,150,20,(String)RtMyDriverMstRt[M100_MyDriverMstRt.ColUpdateUser][3]					+":"	,11,1);
		
		final JTextField  TB_MyDriverListCd				= B100_FrameParts.JTextFieldSet(				150, 50,100,20,MyDriverListCd,11,0);
		final JTextField  TB_MyDriverListName			= B100_FrameParts.JTextFieldSet(				150, 75,250,20,"",11,0);
		final JComboBox   TB_UseWHCD					= B100_FrameParts.JComboBoxSet( 				150,100,200,20,B100_DefaultVariable.WhList[0],11);
		final JTextField  TB_ShippingCompanyCd			= B100_FrameParts.JTextFieldSet(				150,125,100,20,A00000_Main.LoginUserCompany,11,0);
		final JTextField  TB_UseShippingCompanyName		= B100_FrameParts.JTextFieldSet(				150,150,250,20,"",11,0);
		final JTextField  TB_UseUserCd					= B100_FrameParts.JTextFieldSet(				150,175,100,20,A00000_Main.LoginUserId,11,0);
		final JTextField  TB_UseUserName				= B100_FrameParts.JTextFieldSet(				150,200,250,20,A00000_Main.LoginUserName,11,0);
		final JFormattedTextField TB_EntryDate			= B100_FrameParts.JFormattedTextFieldSet(	150,225,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_UpdateDate			= B100_FrameParts.JFormattedTextFieldSet(	150,250,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JTextField  TB_EntryUser					= B100_FrameParts.JTextFieldSet(				150,275,250,20,"",11,0);
		final JTextField  TB_UpdateUser					= B100_FrameParts.JTextFieldSet(				150,300,250,20,"",11,0);
		
		TB_UseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
		
		String LoginUserSpCpName = B100_DefaultVariable.ShippingCompanyList[2][B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true)];
		TB_UseShippingCompanyName.setText(LoginUserSpCpName);
		
		//モード切替ボタン
		JButton ModeChangeBtn = B100_FrameParts.BtnSet(	260, 50,100,20,"新規登録モード",9);
		
		//俺専用ボタン
		JButton ItIsMineBtn = B100_FrameParts.BtnSet(		260,175,100,20,"俺専用or共有",9);
		
		TB_UseWHCD.setEnabled(false);
		TB_ShippingCompanyCd.setEnabled(false);
		TB_UseShippingCompanyName.setEnabled(false);
		TB_UseUserCd.setEnabled(false);
		TB_UseUserName.setEnabled(false);
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		main_fm.add(LB_MyDriverListCd);
		main_fm.add(LB_MyDriverListName);
		main_fm.add(LB_UseWHCD);
		main_fm.add(LB_ShippingCompanyCd);
		main_fm.add(LB_UseShippingCompanyName);
		main_fm.add(LB_UseUserCd);
		main_fm.add(LB_UseUserName);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_MyDriverListCd);
		main_fm.add(TB_MyDriverListName);
		main_fm.add(TB_UseWHCD);
		main_fm.add(TB_ShippingCompanyCd);
		main_fm.add(TB_UseShippingCompanyName);
		main_fm.add(TB_UseUserCd);
		main_fm.add(TB_UseUserName);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		if(!"".equals(MyDriverListCd)) {
			TB_MyDriverListCd.setEnabled(false);
			Object[][] MyDriverMstRt	= MyDriverMstRt(MyDriverListCd);
			if(1==MyDriverMstRt.length) {
				main_fm.add(ModeChangeBtn);
				
				String GetMyDriverListCd			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListCd];				//乗務員リストコード
				String GetMyDriverListName			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListName];			//乗務員リスト名
				String GetUseWHCD					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHCD];						//利用者所属倉庫コード
				String GetUseWHName					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHName];					//利用者所属倉庫名
				String GetUseShippingCompanyCd		= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyCd];		//利用者所属運送会社CD
				String GetUseShippingCompanyName	= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyName];	//利用者所属運送会社名
				String GetUseUserCd					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserCd];					//利用者CD
				String GetUseUserName				= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserName];				//利用者名
				String GetEntryDate					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColEntryDate];					//登録日
				String GetUpdateDate				= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUpdateDate];					//更新日
				String GetEntryUser					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColEntryUser];					//登録者
				String GetUpdateUser				= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUpdateUser];					//更新者
				
				if(GetUseWHCD.equals(A00000_Main.LoginUserWH)&&GetUseShippingCompanyCd.equals(A00000_Main.LoginUserCompany)) {
					main_fm.add(ItIsMineBtn);
				}
				
				TB_MyDriverListCd.setText(GetMyDriverListCd);
				TB_MyDriverListName.setText(GetMyDriverListName);
				TB_UseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetUseWHCD,true));
				TB_ShippingCompanyCd.setText(GetUseShippingCompanyCd);
				TB_UseShippingCompanyName.setText(GetUseShippingCompanyName);
				TB_UseUserCd.setText(GetUseUserCd);
				TB_UseUserName.setText(GetUseUserName);
				TB_EntryDate.setText(GetEntryDate);
				TB_UpdateDate.setText(GetUpdateDate);
				TB_EntryUser.setText(GetEntryUser);
				TB_UpdateUser.setText(GetUpdateUser);
			}else {
				main_fm.add(ItIsMineBtn);
			}
		}else {
			TB_MyDriverListCd.setEnabled(true);
		}
		
		
		main_fm.setVisible(true);
		

		if("".equals(MyDriverListCd)) {
		}else {
			TB_MyDriverListName.requestFocusInWindow();
		}
		RenewFg = true;
		
		//コースコードフォーカス消失時の挙動
		TB_MyDriverListCd.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetMyDriverListCd			= B100_TextControl.Trim(TB_MyDriverListCd.getText());
					if("".equals(GetMyDriverListCd)) {
						
					}else {
						Object[][] MyDriverMstRt	= MyDriverMstRt(GetMyDriverListCd);
						//既存のマスタを新規登録しようとしていたら修正モードで起動しなおし
						if(1==MyDriverMstRt.length) {
							SetX=main_fm.getX();
							SetY=main_fm.getY();

							main_fm.setVisible(false);
							main_fm.dispose();
							MyDriverMstRenewAndCreate(0,0,GetMyDriverListCd);
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetMyDriverListCd			= B100_TextControl.Trim(TB_MyDriverListCd.getText());
					String GetMyDriverListName			= B100_TextControl.Trim(TB_MyDriverListName.getText());
					String GetUseWHCD					= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_UseWHCD.getSelectedIndex()]);
					String GetUseShippingCompanyCd		= B100_TextControl.Trim(TB_ShippingCompanyCd.getText());
					String GetUseShippingCompanyName	= B100_TextControl.Trim(TB_UseShippingCompanyName.getText());
					String GetUseUserCd					= B100_TextControl.Trim(TB_UseUserCd.getText());
					String GetUseUserName				= B100_TextControl.Trim(TB_UseUserName.getText());
					
					boolean KickFG = true;
					
					if("".equals(GetMyDriverListName)) {
						JOptionPane.showMessageDialog(null, "リスト名称は必須やで");
						KickFG = false;
					}
					if(KickFG) {
						if("".equals(GetMyDriverListCd)) {
							String[] MyDriverListCdGet	= M100_MyDriverMstRt.MyDriverListCdGet(1);
							GetMyDriverListCd = MyDriverListCdGet[0];
						}
						
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						String[][] SetString = {
								 {"MyDriverListCd"			,"1","1","Key"	,GetMyDriverListCd}				//乗務員リストコード
								,{"MyDriverListName"		,"1","1",""		,GetMyDriverListName}			//乗務員リスト名
								,{"UseWHCD"					,"1","1",""		,GetUseWHCD}					//利用ユーザー所属倉庫コード
								,{"UseShippingCompanyCd"	,"1","1",""		,GetUseShippingCompanyCd}		//利用ユーザー所属運送会社CD
								,{"UseUserCd"				,"1","1",""		,GetUseUserCd}					//利用ユーザーCD
								,{"EntryDate"				,"1","0",""		,now_dtm}						//登録日
								,{"UpdateDate"				,"1","1",""		,now_dtm}						//更新日
								,{"EntryUser"				,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//登録者
								,{"UpdateUser"				,"1","1",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//更新者
								};
						
						String tgt_table = "KM0125_MyDriverMST";
						String TgtDB = "NYANKO";
						int non_msg_fg = 1;
						A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						MyDriverMstRenewAndCreate(0,0,GetMyDriverListCd);
					}
					RenewFg = true;
				}
			}
		});
		
		//俺専用ボタン押下時の挙動
		ItIsMineBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String GetMyDriverListCd			= B100_TextControl.Trim(TB_MyDriverListCd.getText());
					String GetMyDriverListName			= B100_TextControl.Trim(TB_MyDriverListName.getText());
					String GetUseWHCD					= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_UseWHCD.getSelectedIndex()]);
					String GetUseShippingCompanyCd		= B100_TextControl.Trim(TB_ShippingCompanyCd.getText());
					String GetUseShippingCompanyName	= B100_TextControl.Trim(TB_UseShippingCompanyName.getText());
					String GetUseUserCd					= B100_TextControl.Trim(TB_UseUserCd.getText());
					String GetUseUserName				= B100_TextControl.Trim(TB_UseUserName.getText());
					
					if(("".equals(GetUseWHCD)||GetUseWHCD.equals(A00000_Main.LoginUserWH))&&("".equals(GetUseShippingCompanyCd)||GetUseShippingCompanyCd.equals(A00000_Main.LoginUserCompany))) {
						boolean KickFg = false;
						if(!"".equals(GetUseUserCd)) {
							if(!GetUseUserCd.equals(A00000_Main.LoginUserId)) {
								int option = JOptionPane.showConfirmDialog(null, "他人のマスタを自分専用にしようとしてる？","更新確認", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
								
								if (option == JOptionPane.YES_OPTION){
									KickFg = true;
								}else {
								
								}
							}else {
								JOptionPane.showMessageDialog(null, "チームの共有マスタにします");
								TB_UseUserCd.setText("");
								TB_UseUserName.setText("");
							}
						}else {
							int option = JOptionPane.showConfirmDialog(null, "チームのマスタを自分専用にしようとしてる？","更新確認", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
							
							if (option == JOptionPane.YES_OPTION){
								KickFg = true;
							}else {
							
							}
						}
						
						if(KickFg) {
							TB_UseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
							TB_ShippingCompanyCd.setText(A00000_Main.LoginUserCompany);
							String LoginUserSpCpName = B100_DefaultVariable.ShippingCompanyList[2][B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true)];
							TB_UseShippingCompanyName.setText(LoginUserSpCpName);
							TB_UseUserCd.setText(A00000_Main.LoginUserId);
							TB_UseUserName.setText(A00000_Main.LoginUserName);
						}
						
					}else {
						JOptionPane.showMessageDialog(null, "君はこの倉庫・会社と親子盃交わしてないから、仁義が通らん。変更しちゃいけねぇ");
					}
					
					RenewFg = true;
				}
			}
		});
		
		//モード切替ボタン押下時の挙動
		ModeChangeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				MyDriverMstRenewAndCreate(0,0,"");
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_MyDriverMst_00_Search.MyDriverMstSearch(0, 0);
			}
		});
	}
	
	private static Object[][] MyDriverMstRt(String MyDriverListCd){
		ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
		ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
		ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用ユーザー所属倉庫コード
		ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用ユーザー所属倉庫名
		ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用ユーザー所属運送会社CD
		ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用ユーザー所属運送会社名
		ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用ユーザーCD
		ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用ユーザー名
		ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
		ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
		ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
		ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
		ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
		ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
		boolean AllSearch	= false;
		
		if(null!=MyDriverListCd&&!"".equals(MyDriverListCd)) {SearchMyDriverListCd.add(B100_TextControl.Trim(MyDriverListCd));}
		
		Object[][] MyDriverMstRt	= M100_MyDriverMstRt.MyDriverMstRt(
				 SearchMyDriverListCd
				,SearchMyDriverListName	
				,SearchUseWHCD
				,SearchUseWHName
				,SearchUseShippingCompanyCd
				,SearchUseShippingCompanyName
				,SearchUseUserCd
				,SearchUseUserName
				,SearchEntryDateStr
				,SearchEntryDateEnd
				,SearchUpdateDateStr
				,SearchUpdateDateEnd
				,SearchEntryUser
				,SearchUpdateUser
				,AllSearch
				);
		
		return MyDriverMstRt;
	}
	
	
	
}