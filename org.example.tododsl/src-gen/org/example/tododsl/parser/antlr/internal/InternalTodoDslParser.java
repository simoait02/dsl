package org.example.tododsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.example.tododsl.services.TodoDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalTodoDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_BOOLEAN", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'todo'", "'{'", "'}'", "'category'", "'task'", "'completed'", "'='", "'priority'", "'tag'", "'due'", "';'", "'-'", "'.'", "'URGENT'", "'MOYEN'", "'BAS'", "'NORMAL'"
    };
    public static final int RULE_BOOLEAN=6;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=9;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=10;
    public static final int RULE_ANY_OTHER=11;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=7;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=8;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalTodoDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalTodoDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalTodoDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalTodoDsl.g"; }



     	private TodoDslGrammarAccess grammarAccess;

        public InternalTodoDslParser(TokenStream input, TodoDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "TodoDocument";
       	}

       	@Override
       	protected TodoDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleTodoDocument"
    // InternalTodoDsl.g:65:1: entryRuleTodoDocument returns [EObject current=null] : iv_ruleTodoDocument= ruleTodoDocument EOF ;
    public final EObject entryRuleTodoDocument() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTodoDocument = null;


        try {
            // InternalTodoDsl.g:65:53: (iv_ruleTodoDocument= ruleTodoDocument EOF )
            // InternalTodoDsl.g:66:2: iv_ruleTodoDocument= ruleTodoDocument EOF
            {
             newCompositeNode(grammarAccess.getTodoDocumentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTodoDocument=ruleTodoDocument();

            state._fsp--;

             current =iv_ruleTodoDocument; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTodoDocument"


    // $ANTLR start "ruleTodoDocument"
    // InternalTodoDsl.g:72:1: ruleTodoDocument returns [EObject current=null] : (otherlv_0= 'todo' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_categories_3_0= ruleCategory ) )* ( (lv_tasks_4_0= ruleTask ) )* otherlv_5= '}' ) ;
    public final EObject ruleTodoDocument() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject lv_categories_3_0 = null;

        EObject lv_tasks_4_0 = null;



        	enterRule();

        try {
            // InternalTodoDsl.g:78:2: ( (otherlv_0= 'todo' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_categories_3_0= ruleCategory ) )* ( (lv_tasks_4_0= ruleTask ) )* otherlv_5= '}' ) )
            // InternalTodoDsl.g:79:2: (otherlv_0= 'todo' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_categories_3_0= ruleCategory ) )* ( (lv_tasks_4_0= ruleTask ) )* otherlv_5= '}' )
            {
            // InternalTodoDsl.g:79:2: (otherlv_0= 'todo' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_categories_3_0= ruleCategory ) )* ( (lv_tasks_4_0= ruleTask ) )* otherlv_5= '}' )
            // InternalTodoDsl.g:80:3: otherlv_0= 'todo' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_categories_3_0= ruleCategory ) )* ( (lv_tasks_4_0= ruleTask ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,12,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getTodoDocumentAccess().getTodoKeyword_0());
            		
            // InternalTodoDsl.g:84:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalTodoDsl.g:85:4: (lv_name_1_0= RULE_ID )
            {
            // InternalTodoDsl.g:85:4: (lv_name_1_0= RULE_ID )
            // InternalTodoDsl.g:86:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getTodoDocumentAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTodoDocumentRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getTodoDocumentAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalTodoDsl.g:106:3: ( (lv_categories_3_0= ruleCategory ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==15) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalTodoDsl.g:107:4: (lv_categories_3_0= ruleCategory )
            	    {
            	    // InternalTodoDsl.g:107:4: (lv_categories_3_0= ruleCategory )
            	    // InternalTodoDsl.g:108:5: lv_categories_3_0= ruleCategory
            	    {

            	    					newCompositeNode(grammarAccess.getTodoDocumentAccess().getCategoriesCategoryParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_categories_3_0=ruleCategory();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getTodoDocumentRule());
            	    					}
            	    					add(
            	    						current,
            	    						"categories",
            	    						lv_categories_3_0,
            	    						"org.example.tododsl.TodoDsl.Category");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalTodoDsl.g:125:3: ( (lv_tasks_4_0= ruleTask ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==16) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalTodoDsl.g:126:4: (lv_tasks_4_0= ruleTask )
            	    {
            	    // InternalTodoDsl.g:126:4: (lv_tasks_4_0= ruleTask )
            	    // InternalTodoDsl.g:127:5: lv_tasks_4_0= ruleTask
            	    {

            	    					newCompositeNode(grammarAccess.getTodoDocumentAccess().getTasksTaskParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_tasks_4_0=ruleTask();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getTodoDocumentRule());
            	    					}
            	    					add(
            	    						current,
            	    						"tasks",
            	    						lv_tasks_4_0,
            	    						"org.example.tododsl.TodoDsl.Task");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getTodoDocumentAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTodoDocument"


    // $ANTLR start "entryRuleCategory"
    // InternalTodoDsl.g:152:1: entryRuleCategory returns [EObject current=null] : iv_ruleCategory= ruleCategory EOF ;
    public final EObject entryRuleCategory() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCategory = null;


        try {
            // InternalTodoDsl.g:152:49: (iv_ruleCategory= ruleCategory EOF )
            // InternalTodoDsl.g:153:2: iv_ruleCategory= ruleCategory EOF
            {
             newCompositeNode(grammarAccess.getCategoryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCategory=ruleCategory();

            state._fsp--;

             current =iv_ruleCategory; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCategory"


    // $ANTLR start "ruleCategory"
    // InternalTodoDsl.g:159:1: ruleCategory returns [EObject current=null] : (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_tasks_3_0= ruleTask ) )* otherlv_4= '}' ) ;
    public final EObject ruleCategory() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_tasks_3_0 = null;



        	enterRule();

        try {
            // InternalTodoDsl.g:165:2: ( (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_tasks_3_0= ruleTask ) )* otherlv_4= '}' ) )
            // InternalTodoDsl.g:166:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_tasks_3_0= ruleTask ) )* otherlv_4= '}' )
            {
            // InternalTodoDsl.g:166:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_tasks_3_0= ruleTask ) )* otherlv_4= '}' )
            // InternalTodoDsl.g:167:3: otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_tasks_3_0= ruleTask ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,15,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCategoryAccess().getCategoryKeyword_0());
            		
            // InternalTodoDsl.g:171:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalTodoDsl.g:172:4: (lv_name_1_0= RULE_ID )
            {
            // InternalTodoDsl.g:172:4: (lv_name_1_0= RULE_ID )
            // InternalTodoDsl.g:173:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCategoryAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCategoryRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getCategoryAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalTodoDsl.g:193:3: ( (lv_tasks_3_0= ruleTask ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==16) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalTodoDsl.g:194:4: (lv_tasks_3_0= ruleTask )
            	    {
            	    // InternalTodoDsl.g:194:4: (lv_tasks_3_0= ruleTask )
            	    // InternalTodoDsl.g:195:5: lv_tasks_3_0= ruleTask
            	    {

            	    					newCompositeNode(grammarAccess.getCategoryAccess().getTasksTaskParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_tasks_3_0=ruleTask();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCategoryRule());
            	    					}
            	    					add(
            	    						current,
            	    						"tasks",
            	    						lv_tasks_3_0,
            	    						"org.example.tododsl.TodoDsl.Task");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_4=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCategoryAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCategory"


    // $ANTLR start "entryRuleTask"
    // InternalTodoDsl.g:220:1: entryRuleTask returns [EObject current=null] : iv_ruleTask= ruleTask EOF ;
    public final EObject entryRuleTask() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTask = null;


        try {
            // InternalTodoDsl.g:220:45: (iv_ruleTask= ruleTask EOF )
            // InternalTodoDsl.g:221:2: iv_ruleTask= ruleTask EOF
            {
             newCompositeNode(grammarAccess.getTaskRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTask=ruleTask();

            state._fsp--;

             current =iv_ruleTask; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTask"


    // $ANTLR start "ruleTask"
    // InternalTodoDsl.g:227:1: ruleTask returns [EObject current=null] : (otherlv_0= 'task' ( (lv_description_1_0= RULE_STRING ) ) (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )? (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )? (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )? (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )? (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )? otherlv_17= ';' ) ;
    public final EObject ruleTask() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_description_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_completed_4_0=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_17=null;
        Enumerator lv_priority_7_0 = null;

        EObject lv_tag_10_0 = null;

        EObject lv_dueDate_13_0 = null;



        	enterRule();

        try {
            // InternalTodoDsl.g:233:2: ( (otherlv_0= 'task' ( (lv_description_1_0= RULE_STRING ) ) (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )? (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )? (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )? (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )? (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )? otherlv_17= ';' ) )
            // InternalTodoDsl.g:234:2: (otherlv_0= 'task' ( (lv_description_1_0= RULE_STRING ) ) (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )? (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )? (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )? (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )? (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )? otherlv_17= ';' )
            {
            // InternalTodoDsl.g:234:2: (otherlv_0= 'task' ( (lv_description_1_0= RULE_STRING ) ) (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )? (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )? (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )? (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )? (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )? otherlv_17= ';' )
            // InternalTodoDsl.g:235:3: otherlv_0= 'task' ( (lv_description_1_0= RULE_STRING ) ) (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )? (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )? (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )? (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )? (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )? otherlv_17= ';'
            {
            otherlv_0=(Token)match(input,16,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getTaskAccess().getTaskKeyword_0());
            		
            // InternalTodoDsl.g:239:3: ( (lv_description_1_0= RULE_STRING ) )
            // InternalTodoDsl.g:240:4: (lv_description_1_0= RULE_STRING )
            {
            // InternalTodoDsl.g:240:4: (lv_description_1_0= RULE_STRING )
            // InternalTodoDsl.g:241:5: lv_description_1_0= RULE_STRING
            {
            lv_description_1_0=(Token)match(input,RULE_STRING,FOLLOW_8); 

            					newLeafNode(lv_description_1_0, grammarAccess.getTaskAccess().getDescriptionSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTaskRule());
            					}
            					setWithLastConsumed(
            						current,
            						"description",
            						lv_description_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalTodoDsl.g:257:3: (otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==17) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalTodoDsl.g:258:4: otherlv_2= 'completed' otherlv_3= '=' ( (lv_completed_4_0= RULE_BOOLEAN ) )
                    {
                    otherlv_2=(Token)match(input,17,FOLLOW_9); 

                    				newLeafNode(otherlv_2, grammarAccess.getTaskAccess().getCompletedKeyword_2_0());
                    			
                    otherlv_3=(Token)match(input,18,FOLLOW_10); 

                    				newLeafNode(otherlv_3, grammarAccess.getTaskAccess().getEqualsSignKeyword_2_1());
                    			
                    // InternalTodoDsl.g:266:4: ( (lv_completed_4_0= RULE_BOOLEAN ) )
                    // InternalTodoDsl.g:267:5: (lv_completed_4_0= RULE_BOOLEAN )
                    {
                    // InternalTodoDsl.g:267:5: (lv_completed_4_0= RULE_BOOLEAN )
                    // InternalTodoDsl.g:268:6: lv_completed_4_0= RULE_BOOLEAN
                    {
                    lv_completed_4_0=(Token)match(input,RULE_BOOLEAN,FOLLOW_11); 

                    						newLeafNode(lv_completed_4_0, grammarAccess.getTaskAccess().getCompletedBOOLEANTerminalRuleCall_2_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getTaskRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"completed",
                    							lv_completed_4_0,
                    							"org.example.tododsl.TodoDsl.BOOLEAN");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalTodoDsl.g:285:3: (otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==19) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalTodoDsl.g:286:4: otherlv_5= 'priority' otherlv_6= '=' ( (lv_priority_7_0= rulePriority ) )
                    {
                    otherlv_5=(Token)match(input,19,FOLLOW_9); 

                    				newLeafNode(otherlv_5, grammarAccess.getTaskAccess().getPriorityKeyword_3_0());
                    			
                    otherlv_6=(Token)match(input,18,FOLLOW_12); 

                    				newLeafNode(otherlv_6, grammarAccess.getTaskAccess().getEqualsSignKeyword_3_1());
                    			
                    // InternalTodoDsl.g:294:4: ( (lv_priority_7_0= rulePriority ) )
                    // InternalTodoDsl.g:295:5: (lv_priority_7_0= rulePriority )
                    {
                    // InternalTodoDsl.g:295:5: (lv_priority_7_0= rulePriority )
                    // InternalTodoDsl.g:296:6: lv_priority_7_0= rulePriority
                    {

                    						newCompositeNode(grammarAccess.getTaskAccess().getPriorityPriorityEnumRuleCall_3_2_0());
                    					
                    pushFollow(FOLLOW_13);
                    lv_priority_7_0=rulePriority();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTaskRule());
                    						}
                    						set(
                    							current,
                    							"priority",
                    							lv_priority_7_0,
                    							"org.example.tododsl.TodoDsl.Priority");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalTodoDsl.g:314:3: (otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==20) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalTodoDsl.g:315:4: otherlv_8= 'tag' otherlv_9= '=' ( (lv_tag_10_0= ruleTag ) )
                    {
                    otherlv_8=(Token)match(input,20,FOLLOW_9); 

                    				newLeafNode(otherlv_8, grammarAccess.getTaskAccess().getTagKeyword_4_0());
                    			
                    otherlv_9=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_9, grammarAccess.getTaskAccess().getEqualsSignKeyword_4_1());
                    			
                    // InternalTodoDsl.g:323:4: ( (lv_tag_10_0= ruleTag ) )
                    // InternalTodoDsl.g:324:5: (lv_tag_10_0= ruleTag )
                    {
                    // InternalTodoDsl.g:324:5: (lv_tag_10_0= ruleTag )
                    // InternalTodoDsl.g:325:6: lv_tag_10_0= ruleTag
                    {

                    						newCompositeNode(grammarAccess.getTaskAccess().getTagTagParserRuleCall_4_2_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_tag_10_0=ruleTag();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTaskRule());
                    						}
                    						set(
                    							current,
                    							"tag",
                    							lv_tag_10_0,
                    							"org.example.tododsl.TodoDsl.Tag");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalTodoDsl.g:343:3: (otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==21) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalTodoDsl.g:344:4: otherlv_11= 'due' otherlv_12= '=' ( (lv_dueDate_13_0= ruleDueDate ) )
                    {
                    otherlv_11=(Token)match(input,21,FOLLOW_9); 

                    				newLeafNode(otherlv_11, grammarAccess.getTaskAccess().getDueKeyword_5_0());
                    			
                    otherlv_12=(Token)match(input,18,FOLLOW_15); 

                    				newLeafNode(otherlv_12, grammarAccess.getTaskAccess().getEqualsSignKeyword_5_1());
                    			
                    // InternalTodoDsl.g:352:4: ( (lv_dueDate_13_0= ruleDueDate ) )
                    // InternalTodoDsl.g:353:5: (lv_dueDate_13_0= ruleDueDate )
                    {
                    // InternalTodoDsl.g:353:5: (lv_dueDate_13_0= ruleDueDate )
                    // InternalTodoDsl.g:354:6: lv_dueDate_13_0= ruleDueDate
                    {

                    						newCompositeNode(grammarAccess.getTaskAccess().getDueDateDueDateParserRuleCall_5_2_0());
                    					
                    pushFollow(FOLLOW_16);
                    lv_dueDate_13_0=ruleDueDate();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTaskRule());
                    						}
                    						set(
                    							current,
                    							"dueDate",
                    							lv_dueDate_13_0,
                    							"org.example.tododsl.TodoDsl.DueDate");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalTodoDsl.g:372:3: (otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==15) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalTodoDsl.g:373:4: otherlv_14= 'category' otherlv_15= '=' ( ( ruleQualifiedName ) )
                    {
                    otherlv_14=(Token)match(input,15,FOLLOW_9); 

                    				newLeafNode(otherlv_14, grammarAccess.getTaskAccess().getCategoryKeyword_6_0());
                    			
                    otherlv_15=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_15, grammarAccess.getTaskAccess().getEqualsSignKeyword_6_1());
                    			
                    // InternalTodoDsl.g:381:4: ( ( ruleQualifiedName ) )
                    // InternalTodoDsl.g:382:5: ( ruleQualifiedName )
                    {
                    // InternalTodoDsl.g:382:5: ( ruleQualifiedName )
                    // InternalTodoDsl.g:383:6: ruleQualifiedName
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getTaskRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getTaskAccess().getCategoryCategoryCrossReference_6_2_0());
                    					
                    pushFollow(FOLLOW_17);
                    ruleQualifiedName();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_17=(Token)match(input,22,FOLLOW_2); 

            			newLeafNode(otherlv_17, grammarAccess.getTaskAccess().getSemicolonKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTask"


    // $ANTLR start "entryRuleTag"
    // InternalTodoDsl.g:406:1: entryRuleTag returns [EObject current=null] : iv_ruleTag= ruleTag EOF ;
    public final EObject entryRuleTag() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTag = null;


        try {
            // InternalTodoDsl.g:406:44: (iv_ruleTag= ruleTag EOF )
            // InternalTodoDsl.g:407:2: iv_ruleTag= ruleTag EOF
            {
             newCompositeNode(grammarAccess.getTagRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTag=ruleTag();

            state._fsp--;

             current =iv_ruleTag; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTag"


    // $ANTLR start "ruleTag"
    // InternalTodoDsl.g:413:1: ruleTag returns [EObject current=null] : ( (lv_name_0_0= RULE_ID ) ) ;
    public final EObject ruleTag() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;


        	enterRule();

        try {
            // InternalTodoDsl.g:419:2: ( ( (lv_name_0_0= RULE_ID ) ) )
            // InternalTodoDsl.g:420:2: ( (lv_name_0_0= RULE_ID ) )
            {
            // InternalTodoDsl.g:420:2: ( (lv_name_0_0= RULE_ID ) )
            // InternalTodoDsl.g:421:3: (lv_name_0_0= RULE_ID )
            {
            // InternalTodoDsl.g:421:3: (lv_name_0_0= RULE_ID )
            // InternalTodoDsl.g:422:4: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            				newLeafNode(lv_name_0_0, grammarAccess.getTagAccess().getNameIDTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getTagRule());
            				}
            				setWithLastConsumed(
            					current,
            					"name",
            					lv_name_0_0,
            					"org.eclipse.xtext.common.Terminals.ID");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTag"


    // $ANTLR start "entryRuleDueDate"
    // InternalTodoDsl.g:441:1: entryRuleDueDate returns [EObject current=null] : iv_ruleDueDate= ruleDueDate EOF ;
    public final EObject entryRuleDueDate() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDueDate = null;


        try {
            // InternalTodoDsl.g:441:48: (iv_ruleDueDate= ruleDueDate EOF )
            // InternalTodoDsl.g:442:2: iv_ruleDueDate= ruleDueDate EOF
            {
             newCompositeNode(grammarAccess.getDueDateRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDueDate=ruleDueDate();

            state._fsp--;

             current =iv_ruleDueDate; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDueDate"


    // $ANTLR start "ruleDueDate"
    // InternalTodoDsl.g:448:1: ruleDueDate returns [EObject current=null] : ( ( (lv_year_0_0= RULE_INT ) ) otherlv_1= '-' ( (lv_month_2_0= RULE_INT ) ) otherlv_3= '-' ( (lv_day_4_0= RULE_INT ) ) ) ;
    public final EObject ruleDueDate() throws RecognitionException {
        EObject current = null;

        Token lv_year_0_0=null;
        Token otherlv_1=null;
        Token lv_month_2_0=null;
        Token otherlv_3=null;
        Token lv_day_4_0=null;


        	enterRule();

        try {
            // InternalTodoDsl.g:454:2: ( ( ( (lv_year_0_0= RULE_INT ) ) otherlv_1= '-' ( (lv_month_2_0= RULE_INT ) ) otherlv_3= '-' ( (lv_day_4_0= RULE_INT ) ) ) )
            // InternalTodoDsl.g:455:2: ( ( (lv_year_0_0= RULE_INT ) ) otherlv_1= '-' ( (lv_month_2_0= RULE_INT ) ) otherlv_3= '-' ( (lv_day_4_0= RULE_INT ) ) )
            {
            // InternalTodoDsl.g:455:2: ( ( (lv_year_0_0= RULE_INT ) ) otherlv_1= '-' ( (lv_month_2_0= RULE_INT ) ) otherlv_3= '-' ( (lv_day_4_0= RULE_INT ) ) )
            // InternalTodoDsl.g:456:3: ( (lv_year_0_0= RULE_INT ) ) otherlv_1= '-' ( (lv_month_2_0= RULE_INT ) ) otherlv_3= '-' ( (lv_day_4_0= RULE_INT ) )
            {
            // InternalTodoDsl.g:456:3: ( (lv_year_0_0= RULE_INT ) )
            // InternalTodoDsl.g:457:4: (lv_year_0_0= RULE_INT )
            {
            // InternalTodoDsl.g:457:4: (lv_year_0_0= RULE_INT )
            // InternalTodoDsl.g:458:5: lv_year_0_0= RULE_INT
            {
            lv_year_0_0=(Token)match(input,RULE_INT,FOLLOW_18); 

            					newLeafNode(lv_year_0_0, grammarAccess.getDueDateAccess().getYearINTTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDueDateRule());
            					}
            					setWithLastConsumed(
            						current,
            						"year",
            						lv_year_0_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_1=(Token)match(input,23,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getDueDateAccess().getHyphenMinusKeyword_1());
            		
            // InternalTodoDsl.g:478:3: ( (lv_month_2_0= RULE_INT ) )
            // InternalTodoDsl.g:479:4: (lv_month_2_0= RULE_INT )
            {
            // InternalTodoDsl.g:479:4: (lv_month_2_0= RULE_INT )
            // InternalTodoDsl.g:480:5: lv_month_2_0= RULE_INT
            {
            lv_month_2_0=(Token)match(input,RULE_INT,FOLLOW_18); 

            					newLeafNode(lv_month_2_0, grammarAccess.getDueDateAccess().getMonthINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDueDateRule());
            					}
            					setWithLastConsumed(
            						current,
            						"month",
            						lv_month_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,23,FOLLOW_15); 

            			newLeafNode(otherlv_3, grammarAccess.getDueDateAccess().getHyphenMinusKeyword_3());
            		
            // InternalTodoDsl.g:500:3: ( (lv_day_4_0= RULE_INT ) )
            // InternalTodoDsl.g:501:4: (lv_day_4_0= RULE_INT )
            {
            // InternalTodoDsl.g:501:4: (lv_day_4_0= RULE_INT )
            // InternalTodoDsl.g:502:5: lv_day_4_0= RULE_INT
            {
            lv_day_4_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_day_4_0, grammarAccess.getDueDateAccess().getDayINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDueDateRule());
            					}
            					setWithLastConsumed(
            						current,
            						"day",
            						lv_day_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDueDate"


    // $ANTLR start "entryRuleQualifiedName"
    // InternalTodoDsl.g:522:1: entryRuleQualifiedName returns [String current=null] : iv_ruleQualifiedName= ruleQualifiedName EOF ;
    public final String entryRuleQualifiedName() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleQualifiedName = null;


        try {
            // InternalTodoDsl.g:522:53: (iv_ruleQualifiedName= ruleQualifiedName EOF )
            // InternalTodoDsl.g:523:2: iv_ruleQualifiedName= ruleQualifiedName EOF
            {
             newCompositeNode(grammarAccess.getQualifiedNameRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleQualifiedName=ruleQualifiedName();

            state._fsp--;

             current =iv_ruleQualifiedName.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleQualifiedName"


    // $ANTLR start "ruleQualifiedName"
    // InternalTodoDsl.g:529:1: ruleQualifiedName returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* ) ;
    public final AntlrDatatypeRuleToken ruleQualifiedName() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token kw=null;
        Token this_ID_2=null;


        	enterRule();

        try {
            // InternalTodoDsl.g:535:2: ( (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* ) )
            // InternalTodoDsl.g:536:2: (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* )
            {
            // InternalTodoDsl.g:536:2: (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* )
            // InternalTodoDsl.g:537:3: this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )*
            {
            this_ID_0=(Token)match(input,RULE_ID,FOLLOW_19); 

            			current.merge(this_ID_0);
            		

            			newLeafNode(this_ID_0, grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_0());
            		
            // InternalTodoDsl.g:544:3: (kw= '.' this_ID_2= RULE_ID )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==24) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalTodoDsl.g:545:4: kw= '.' this_ID_2= RULE_ID
            	    {
            	    kw=(Token)match(input,24,FOLLOW_3); 

            	    				current.merge(kw);
            	    				newLeafNode(kw, grammarAccess.getQualifiedNameAccess().getFullStopKeyword_1_0());
            	    			
            	    this_ID_2=(Token)match(input,RULE_ID,FOLLOW_19); 

            	    				current.merge(this_ID_2);
            	    			

            	    				newLeafNode(this_ID_2, grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_1_1());
            	    			

            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleQualifiedName"


    // $ANTLR start "rulePriority"
    // InternalTodoDsl.g:562:1: rulePriority returns [Enumerator current=null] : ( (enumLiteral_0= 'URGENT' ) | (enumLiteral_1= 'MOYEN' ) | (enumLiteral_2= 'BAS' ) | (enumLiteral_3= 'NORMAL' ) ) ;
    public final Enumerator rulePriority() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalTodoDsl.g:568:2: ( ( (enumLiteral_0= 'URGENT' ) | (enumLiteral_1= 'MOYEN' ) | (enumLiteral_2= 'BAS' ) | (enumLiteral_3= 'NORMAL' ) ) )
            // InternalTodoDsl.g:569:2: ( (enumLiteral_0= 'URGENT' ) | (enumLiteral_1= 'MOYEN' ) | (enumLiteral_2= 'BAS' ) | (enumLiteral_3= 'NORMAL' ) )
            {
            // InternalTodoDsl.g:569:2: ( (enumLiteral_0= 'URGENT' ) | (enumLiteral_1= 'MOYEN' ) | (enumLiteral_2= 'BAS' ) | (enumLiteral_3= 'NORMAL' ) )
            int alt10=4;
            switch ( input.LA(1) ) {
            case 25:
                {
                alt10=1;
                }
                break;
            case 26:
                {
                alt10=2;
                }
                break;
            case 27:
                {
                alt10=3;
                }
                break;
            case 28:
                {
                alt10=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // InternalTodoDsl.g:570:3: (enumLiteral_0= 'URGENT' )
                    {
                    // InternalTodoDsl.g:570:3: (enumLiteral_0= 'URGENT' )
                    // InternalTodoDsl.g:571:4: enumLiteral_0= 'URGENT'
                    {
                    enumLiteral_0=(Token)match(input,25,FOLLOW_2); 

                    				current = grammarAccess.getPriorityAccess().getURGENTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPriorityAccess().getURGENTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalTodoDsl.g:578:3: (enumLiteral_1= 'MOYEN' )
                    {
                    // InternalTodoDsl.g:578:3: (enumLiteral_1= 'MOYEN' )
                    // InternalTodoDsl.g:579:4: enumLiteral_1= 'MOYEN'
                    {
                    enumLiteral_1=(Token)match(input,26,FOLLOW_2); 

                    				current = grammarAccess.getPriorityAccess().getMOYENEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPriorityAccess().getMOYENEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalTodoDsl.g:586:3: (enumLiteral_2= 'BAS' )
                    {
                    // InternalTodoDsl.g:586:3: (enumLiteral_2= 'BAS' )
                    // InternalTodoDsl.g:587:4: enumLiteral_2= 'BAS'
                    {
                    enumLiteral_2=(Token)match(input,27,FOLLOW_2); 

                    				current = grammarAccess.getPriorityAccess().getBASEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getPriorityAccess().getBASEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalTodoDsl.g:594:3: (enumLiteral_3= 'NORMAL' )
                    {
                    // InternalTodoDsl.g:594:3: (enumLiteral_3= 'NORMAL' )
                    // InternalTodoDsl.g:595:4: enumLiteral_3= 'NORMAL'
                    {
                    enumLiteral_3=(Token)match(input,28,FOLLOW_2); 

                    				current = grammarAccess.getPriorityAccess().getNORMALEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getPriorityAccess().getNORMALEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePriority"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x000000000001C000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000014000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x00000000007A8000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000788000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x000000001E000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000708000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000608000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000080L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000408000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000001000002L});

}