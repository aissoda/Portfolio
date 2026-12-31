import {SquareArrowRightExit} from 'lucide-react';
import UserProfile from "./UserProfile.tsx";

type SidebarFooterProps={
    collapsed: boolean;
    csrfToken?: string;
    csrfParameter:string
    userName: string;
    userEmail: string;
};

export default function SidebarFooter({collapsed,csrfToken,csrfParameter,userName,userEmail}:SidebarFooterProps){
    return(
        <footer className="sidebar-footer">
            <div className="sidebar-footer-row">
            <UserProfile collapsed={collapsed} name={userName} email={userEmail}/>

            <form action ="/logout" method="post">
                {csrfToken && (
                    <input
                        type="hidden"
                        name={csrfParameter}
                        value={csrfToken}
                    />
                )}

                <button
                    type="submit"
                    className="sidebar-logout"
                    aria-label="Logout"
                    title="Logout"
                >
                    <SquareArrowRightExit
                        size={23}
                        aria-hidden={true}
                    />
                </button>
            </form>
            </div>
        </footer>
    )
}