import java.awt.event.ActionEvent;
import java.sql.Timestamp;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class WT100_Okuridata_10_AnySomeEntry{
	//任意届先への出荷指示データを一括登録する
	static int SetX;
	static int SetY;
	static boolean RenewFg;

	public static void OkuridataAnySomeEntry(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		String Nextday = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1450,750,"Corgi00出荷予定一括登録（任意届先）　WT100_Okuridata_10_AnySomeEntry","SP");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00出荷予定一括登録（任意届先）.png");
			}
		});
		
		Object[][] RtOkuridataAnySomeEntrySourceDataView	= WT100_Okuridata_11_AnySomeEntrySourceDataView.RtOkuridataAnySomeEntrySourceDataView();
		
		JLabel LB_PlanDate 	= B100_FrameParts.JLabelSet(  0, 40,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanDate][3]	+":"	,11,1);
		JLabel LB_ClWh 		= B100_FrameParts.JLabelSet(560, 40, 90,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClWh][3]		+":"	,11,1);
		JLabel LB_ClCd 		= B100_FrameParts.JLabelSet(560, 65, 90,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClCd][3]		+":"	,11,1);
		
		final JFormattedTextField TB_PlanDate		= B100_FrameParts.JFormattedTextFieldSet(	100,40, 70,20,Nextday	,11,0,"YYYY/MM/DD");		//出荷予定日
		final JComboBox TB_ClWh	= B100_FrameParts.JComboBoxSet(	650, 40,300,20,B100_DefaultVariable.WhList[0],11);			//担当倉庫
		final JComboBox TB_ClCd	= B100_FrameParts.JComboBoxSet(	650, 65,300,20,B100_DefaultVariable.ClList[0],11);			//荷主CD

		//予定日進む戻るボタン
		JButton PlanDateAfterBtn	= B100_FrameParts.BtnSet(										170,40, 40,10,"▲",6);
		JButton PlanDateBeforeBtn	= B100_FrameParts.BtnSet(										170,50, 40,10,"▼",6);
		
		TB_ClWh.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.ClWh,true));
		TB_ClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ClList[1],A00000_Main.ClCd,true));
		
		TB_ClWh.setEnabled(false);
		TB_ClCd.setEnabled(false);
		
		main_fm.add(LB_PlanDate);
		main_fm.add(LB_ClWh);
		main_fm.add(LB_ClCd);
		
		main_fm.add(TB_PlanDate);
		main_fm.add(PlanDateAfterBtn);
		main_fm.add(PlanDateBeforeBtn);
		main_fm.add(TB_ClWh);
		main_fm.add(TB_ClCd);
		
		//予定日進む戻るボタン押下事の挙動
		PlanDateAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String NowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
				String GetDate = TB_PlanDate.getText();
				String SetDate = NowDate;
				if(null==GetDate||"".equals(GetDate)) {
				}else {
					Timestamp WT	= B100_DateTimeControl.dtmTimestamp2(GetDate)[0];
					WT				= B100_DateTimeControl.ndate_after(WT, 1);
					SetDate			= B100_DateTimeControl.dtmString2(WT)[0];
				}
				TB_PlanDate.setText(SetDate);
			}
		});
		PlanDateBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String NowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
				String GetDate = TB_PlanDate.getText();
				String SetDate = NowDate;
				if(null==GetDate||"".equals(GetDate)) {
				}else {
					Timestamp WT	= B100_DateTimeControl.dtmTimestamp2(GetDate)[0];
					WT				= B100_DateTimeControl.ndate_before(WT, 1);
					SetDate			= B100_DateTimeControl.dtmString2(WT)[0];
				}
				TB_PlanDate.setText(SetDate);
			}
		});
		
		JLabel LB_Msg		= B100_FrameParts.JLabelSet(  30,65,500,20,"バラ以外の荷主商品コードを指定する場合、荷姿数量で指定してください"		,11,0);
		JLabel LB_Msg2		= B100_FrameParts.JLabelSet(  30,85,500,20,"EX)荷主商品CD:A001-ctが、商品:CDA001　入数:6　なら予定数10は60に換算されます"		,11,0);
		LB_Msg.setForeground(B100_FrameParts.SelectColer("Red"));
		main_fm.add(LB_Msg);
		LB_Msg2.setForeground(B100_FrameParts.SelectColer("Red"));
		main_fm.add(LB_Msg2);
		
		JLabel LB_ClDeliNo	= B100_FrameParts.JLabelSet(  20,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClDeliNo][3]		,11,2);
		JLabel LB_DeName	= B100_FrameParts.JLabelSet( 130,120,150,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeName][3]		,11,2);
		JLabel LB_DePost	= B100_FrameParts.JLabelSet( 290,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDePost][3]		,11,2);
		JLabel LB_DeAdd01	= B100_FrameParts.JLabelSet( 400,120,150,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd01][3]		,11,2);
		JLabel LB_DeAdd02	= B100_FrameParts.JLabelSet( 560,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd02][3]		,11,2);
		JLabel LB_DeTel		= B100_FrameParts.JLabelSet( 670,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeTel][3]			,11,2);
		JLabel LB_ClItemCd	= B100_FrameParts.JLabelSet( 780,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClItemCd][3]		,11,2);
		JLabel LB_lot		= B100_FrameParts.JLabelSet( 890,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.Collot][3]			,11,2);
		JLabel LB_ExpDate	= B100_FrameParts.JLabelSet(1000,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColExpDate][3]		,11,2);
		JLabel LB_PlanQty	= B100_FrameParts.JLabelSet(1110,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty][3]		,11,2);
		JLabel LB_HdCom		= B100_FrameParts.JLabelSet(1220,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColHdCom][3]			,11,2);
		JLabel LB_MsCom		= B100_FrameParts.JLabelSet(1330,120,100,20,(String)RtOkuridataAnySomeEntrySourceDataView[WT100_Okuridata_11_AnySomeEntrySourceDataView.ColMsCom][3]			,11,2);
		
		final JTextArea TB_ClDeliNo		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_DeName		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_DePost		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_DeAdd01		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_DeAdd02		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_DeTel		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_ClItemCd		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_lot			= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_ExpDate		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_PlanQty		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_HdCom		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_MsCom		= B100_FrameParts.JTextAreaSet(11);
		
		JScrollPane SPClDeliNo	= B100_FrameParts.JScrollPaneSet(  20,140,100,500,TB_ClDeliNo);
		JScrollPane SPDeName	= B100_FrameParts.JScrollPaneSet( 130,140,150,500,TB_DeName);
		JScrollPane SPDePost	= B100_FrameParts.JScrollPaneSet( 290,140,100,500,TB_DePost);
		JScrollPane SPDeAdd01	= B100_FrameParts.JScrollPaneSet( 400,140,150,500,TB_DeAdd01);
		JScrollPane SPDeAdd02	= B100_FrameParts.JScrollPaneSet( 560,140,100,500,TB_DeAdd02);
		JScrollPane SPDeTel		= B100_FrameParts.JScrollPaneSet( 670,140,100,500,TB_DeTel);
		JScrollPane SPClItemCd	= B100_FrameParts.JScrollPaneSet( 780,140,100,500,TB_ClItemCd);
		JScrollPane SPlot		= B100_FrameParts.JScrollPaneSet( 890,140,100,500,TB_lot);
		JScrollPane SPExpDate	= B100_FrameParts.JScrollPaneSet(1000,140,100,500,TB_ExpDate);
		JScrollPane SPPlanQty	= B100_FrameParts.JScrollPaneSet(1110,140,100,500,TB_PlanQty);
		JScrollPane SPHdCom		= B100_FrameParts.JScrollPaneSet(1220,140,100,500,TB_HdCom);
		JScrollPane SPMsCom		= B100_FrameParts.JScrollPaneSet(1330,140,100,500,TB_MsCom);
		
		TB_DeName.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_DeAdd01.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_ClItemCd.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_PlanQty.setBackground(B100_FrameParts.SelectColer("Entry"));
		
		main_fm.add(LB_ClDeliNo);
		main_fm.add(LB_DeName);
		main_fm.add(LB_DePost);
		main_fm.add(LB_DeAdd01);
		main_fm.add(LB_DeAdd02);
		main_fm.add(LB_DeTel);
		main_fm.add(LB_ClItemCd);
		main_fm.add(LB_lot);
		main_fm.add(LB_ExpDate);
		main_fm.add(LB_PlanQty);
		main_fm.add(LB_HdCom);
		main_fm.add(LB_MsCom);
		
		main_fm.add(SPClDeliNo);
		main_fm.add(SPDeName);
		main_fm.add(SPDePost);
		main_fm.add(SPDeAdd01);
		main_fm.add(SPDeAdd02);
		main_fm.add(SPDeTel);
		main_fm.add(SPClItemCd);
		main_fm.add(SPlot);
		main_fm.add(SPExpDate);
		main_fm.add(SPPlanQty);
		main_fm.add(SPHdCom);
		main_fm.add(SPMsCom);
		
		//CSV取込ボタン
		JButton CsvGetBtn = B100_FrameParts.BtnSet(			 30,655,100,20,"csv取込"		,11);
		main_fm.add(CsvGetBtn);
		
		//Excel取込ボタン
		JButton ExcelGetBtn = B100_FrameParts.BtnSet(			150,655,100,20,"Excel取込"		,11);
		main_fm.add(ExcelGetBtn);
		
		//一回全消去ボタン
		JButton AllClearBtn = B100_FrameParts.BtnSet(			270,655,100,20,"一回全消去"		,11);
		main_fm.add(AllClearBtn);
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//一回全消去ボタン押下時の挙動
		AllClearBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg	= false;
					
					TB_ClDeliNo.setText("");
					TB_DeName.setText("");
					TB_DePost.setText("");
					TB_DeAdd01.setText("");
					TB_DeAdd02.setText("");
					TB_DeTel.setText("");
					TB_ClItemCd.setText("");
					TB_lot.setText("");
					TB_ExpDate.setText("");
					TB_PlanQty.setText("");
					TB_HdCom.setText("");
					TB_MsCom.setText("");
					
					RenewFg	= true;
				}
			}
		});
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg	= false;
					
					String GetPlanDate	= TB_PlanDate.getText();
					String GetClWh		= B100_DefaultVariable.WhList[1][TB_ClWh.getSelectedIndex()];
					String GetClCd		= B100_DefaultVariable.ClList[1][TB_ClCd.getSelectedIndex()];
					
					
					String GetClDeliNo	= TB_ClDeliNo.getText();
					String GetDeName	= TB_DeName.getText();
					String GetDePost	= TB_DePost.getText();
					String GetDeAdd01	= TB_DeAdd01.getText();
					String GetDeAdd02	= TB_DeAdd02.getText();
					String GetDeTel		= TB_DeTel.getText();
					String GetClItemCd	= TB_ClItemCd.getText();
					String Getlot		= TB_lot.getText();
					String GetExpDate	= TB_ExpDate.getText();
					String GetPlanQty	= TB_PlanQty.getText();
					String GetHdCom		= TB_HdCom.getText();
					String GetMsCom		= TB_MsCom.getText();
					
					String[] ArrayClDeliNo	= GetClDeliNo.split("\n");
					String[] ArrayDeName	= GetDeName.split("\n");
					String[] ArrayDePost	= GetDePost.split("\n");
					String[] ArrayDeAdd01	= GetDeAdd01.split("\n");
					String[] ArrayDeAdd02	= GetDeAdd02.split("\n");
					String[] ArrayDeTel		= GetDeTel.split("\n");
					String[] ArrayClItemCd	= GetClItemCd.split("\n");
					String[] Arraylot		= Getlot.split("\n");
					String[] ArrayExpDate	= GetExpDate.split("\n");
					String[] ArrayPlanQty	= GetPlanQty.split("\n");
					String[] ArrayHdCom		= GetHdCom.split("\n");
					String[] ArrayMsCom		= GetMsCom.split("\n");
					
					int RowCount = ArrayClDeliNo.length;
					if(RowCount<ArrayClDeliNo.length	) {RowCount = ArrayClDeliNo.length;}
					if(RowCount<ArrayDeName.length		) {RowCount = ArrayDeName.length;}
					if(RowCount<ArrayDePost.length		) {RowCount = ArrayDePost.length;}
					if(RowCount<ArrayDeAdd01.length		) {RowCount = ArrayDeAdd01.length;}
					if(RowCount<ArrayDeAdd02.length		) {RowCount = ArrayDeAdd02.length;}
					if(RowCount<ArrayDeTel.length		) {RowCount = ArrayDeTel.length;}
					if(RowCount<ArrayClItemCd.length	) {RowCount = ArrayClItemCd.length;}
					if(RowCount<Arraylot.length			) {RowCount = Arraylot.length;}
					if(RowCount<ArrayExpDate.length		) {RowCount = ArrayExpDate.length;}
					if(RowCount<ArrayPlanQty.length		) {RowCount = ArrayPlanQty.length;}
					if(RowCount<ArrayHdCom.length		) {RowCount = ArrayHdCom.length;}
					if(RowCount<ArrayMsCom.length		) {RowCount = ArrayMsCom.length;}
					
					String[][] SetOb	= new String[RowCount][WT100_Okuridata_11_AnySomeEntrySourceDataView.RtOkuridataAnySomeEntrySourceDataView().length];
					
					for(int i=0;i<RowCount;i++) {
						SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClWh]		= GetClWh;
						SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClCd]		= GetClCd;
						SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanDate]	= GetPlanDate;
						
						if(i<ArrayClDeliNo.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClDeliNo] 	= ArrayClDeliNo[i];}
						if(i<ArrayDeName.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeName] 		= ArrayDeName[i];}
						if(i<ArrayDePost.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDePost] 		= ArrayDePost[i];}
						if(i<ArrayDeAdd01.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd01] 		= ArrayDeAdd01[i];}
						if(i<ArrayDeAdd02.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd02] 		= ArrayDeAdd02[i];}
						if(i<ArrayDeTel.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeTel] 		= ArrayDeTel[i];}
						if(i<ArrayClItemCd.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClItemCd] 	= ArrayClItemCd[i];}
						if(i<Arraylot.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.Collot] 			= Arraylot[i];}
						if(i<ArrayExpDate.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColExpDate] 		= ArrayExpDate[i];}
						if(i<ArrayPlanQty.length	) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty] 		= ArrayPlanQty[i];}
						if(i<ArrayHdCom.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColHdCom] 		= ArrayHdCom[i];}
						if(i<ArrayMsCom.length		) {SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColMsCom] 		= ArrayMsCom[i];}
						
						for(int i01=0;i01<SetOb[i].length;i01++) {
							SetOb[i][i01]	= B100_TextControl.Trim(SetOb[i][i01]);
						}
						SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColExpDate]	= B100_TextControl.TextToDate(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColExpDate]);
						SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty]	= ""+B100_TextControl.TextToInt(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty]);
					}
					
					RowCount	= 0;
					for(int i=0;i<SetOb.length;i++) {
						if(0==B100_TextControl.TextToInt(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty]) || 
								("".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClDeliNo])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeName])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDePost])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd01])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd02])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeTel])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClItemCd])
								)
								) {
							
						}else {
							RowCount	= RowCount+1;
						}
					}
					
					String[][] EntryData	= new String[RowCount][WT100_Okuridata_11_AnySomeEntrySourceDataView.RtOkuridataAnySomeEntrySourceDataView().length];
					
					RowCount	= 0;
					
					for(int i=0;i<SetOb.length;i++) {
						if(0==B100_TextControl.TextToInt(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColPlanQty]) || 
								("".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClDeliNo])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeName])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDePost])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd01])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeAdd02])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColDeTel])
								&&"".equals(SetOb[i][WT100_Okuridata_11_AnySomeEntrySourceDataView.ColClItemCd])
								)
								) {
							
						}else {
							for(int i01=0;i01<SetOb[i].length;i01++) {
								EntryData[RowCount][i01]	= SetOb[i][i01];
							}
							RowCount	= RowCount+1;
						}
					}
					
					if(0<RowCount) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WT100_Okuridata_11_AnySomeEntrySourceDataView.OkuridataAnySomeEntrySourceDataView(0,0,EntryData);
					}
					
					RenewFg	= true;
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
				A00001_WorkMain.WorkMain(0,0);
			}
		});
	}
}