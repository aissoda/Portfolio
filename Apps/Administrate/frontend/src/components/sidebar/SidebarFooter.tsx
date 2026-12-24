import {SquareArrowRightExit} from 'lucide-react';
import UserProfile from "./UserProfile.tsx";

type SidebarFooterProps={
    collapsed: boolean;
    csrfToken?: string;
    csrfParameter:string
}

export default function SidebarFooter({collapsed,csrfToken,csrfParameter}:SidebarFooterProps){
    return(
        <footer className="sidebar-footer">
            <div className="sidebar-footer-row">
            <UserProfile collapsed={collapsed} name="Admin" email="admin"/>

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